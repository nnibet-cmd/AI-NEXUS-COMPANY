import "dotenv/config";
import express from "express";
import cors from "cors";
import helmet from "helmet";
import rateLimit from "express-rate-limit";
import { timingSafeEqual } from "node:crypto";
import { agents, type AgentId } from "./agents.js";
import { generateWithProvider } from "./providers.js";
import {
  createTask,
  getTask,
  getTasks,
  getAudit,
  saveTask,
  type Task
} from "./tasks.js";

type Provider = "gemini" | "openai" | "openrouter";

const app = express();

app.use(helmet());
app.use(cors({ origin: process.env.CORS_ORIGIN || "*" }));
app.use(express.json({ limit: "1mb" }));
app.use(rateLimit({ windowMs: 60_000, limit: 30 }));

function validOwnerToken(req: express.Request): boolean {
  const expected = process.env.OWNER_APPROVAL_TOKEN;
  const supplied = req.header("x-owner-approval-token");

  if (!expected || !supplied) return false;

  const a = Buffer.from(expected);
  const b = Buffer.from(supplied);

  return a.length === b.length && timingSafeEqual(a, b);
}

async function executeTask(taskId: string): Promise<Task | undefined> {
  const task = getTask(taskId);

  if (!task || task.status !== "QUEUED") return task;

  task.status = "RUNNING";
  saveTask(task, "TASK_STARTED");

  try {
    const agent = agents.find(item => item.id === task.agentId);
    if (!agent) throw new Error("Agent not found");

    const answer = await generateWithProvider(
      task.provider,
      `${agent.instruction}\nRespond in the same language as the user. Be accurate. Do not claim external actions were performed.`,
      task.message
    );

    if (!answer.trim()) throw new Error("AI provider returned an empty response");

    task.status = "COMPLETED";
    task.result = answer;
    task.error = undefined;
    saveTask(task, "TASK_COMPLETED");
  } catch (error) {
    task.status = "FAILED";
    task.error = error instanceof Error ? error.message : "Unexpected execution error";
    saveTask(task, "TASK_FAILED", task.error);
  }

  return getTask(taskId);
}

app.get("/health", (_req, res) => {
  res.json({ status: "ok", service: "NOVATRIX AI API" });
});

app.get("/api/agents", (_req, res) => {
  res.json({ agents });
});

// Dedicated workspace for each NOVATRIX AI agent.
app.get("/api/agents/:id/workspace", (req, res) => {
  const agent = agents.find(item => item.id === req.params.id);

  if (!agent) {
    return res.status(404).json({ error: "Agent not found" });
  }

  const allAgentTasks = getTasks().filter(
    task => task.agentId === agent.id
  );

  const counts = {
    total: allAgentTasks.length,
    pendingApproval: allAgentTasks.filter(task => task.status === "PENDING_APPROVAL").length,
    queued: allAgentTasks.filter(task => task.status === "QUEUED").length,
    running: allAgentTasks.filter(task => task.status === "RUNNING").length,
    completed: allAgentTasks.filter(task => task.status === "COMPLETED").length,
    failed: allAgentTasks.filter(task => task.status === "FAILED").length,
    rejected: allAgentTasks.filter(task => task.status === "REJECTED").length
  };

  return res.json({
    agent,
    counts,
    tasks: allAgentTasks.slice(0, 30)
  });
});

app.get("/api/providers", (_req, res) => {
  res.json({
    providers: {
      gemini: {
        configured: Boolean(process.env.GEMINI_API_KEY?.trim()),
        model: process.env.GEMINI_MODEL || "gemini-2.5-flash"
      },
      openai: {
        configured: Boolean(process.env.OPENAI_API_KEY?.trim()),
        model: process.env.OPENAI_MODEL || "gpt-4.1-mini"
      },
      openrouter: {
        configured: Boolean(process.env.OPENROUTER_API_KEY?.trim()),
        model: process.env.OPENROUTER_MODEL || "openrouter/free"
      }
    }
  });
});

app.post("/api/chat", async (req, res) => {
  const { message, agentId, provider } = req.body as {
    message?: string;
    agentId?: AgentId;
    provider?: Provider;
  };

  if (!message || typeof message !== "string" || !message.trim() || message.length > 12000) {
    return res.status(400).json({ error: "A valid message is required (maximum 12000 characters)" });
  }

  const agent = agents.find(item => item.id === (agentId || "ceo"));
  if (!agent) return res.status(400).json({ error: "Unknown agentId" });

  const selectedProvider = provider || "gemini";
  if (!["gemini", "openai", "openrouter"].includes(selectedProvider)) {
    return res.status(400).json({ error: "Unknown provider" });
  }

  // Chat and task requests share one policy so sensitive requests cannot bypass owner approval.
  const task = createTask(agent.id, message.trim(), selectedProvider);

  if (task.status === "PENDING_APPROVAL") {
    return res.status(202).json({
      agentId: agent.id,
      provider: selectedProvider,
      approvalRequired: true,
      task
    });
  }

  const result = await executeTask(task.id);
  if (!result) return res.status(500).json({ error: "Task execution result unavailable" });

  if (result.status === "FAILED") {
    return res.status(502).json({ error: result.error || "AI provider request failed", task: result });
  }

  return res.status(200).json({
    agentId: agent.id,
    provider: selectedProvider,
    approvalRequired: false,
    answer: result.result || "",
    task: result
  });
});
app.post("/api/tasks", async (req, res) => {
  const { message, agentId, provider } = req.body as {
    message?: string;
    agentId?: AgentId;
    provider?: Provider;
  };

  if (!message || typeof message !== "string" || message.length > 12000) {
    return res.status(400).json({ error: "A valid message is required" });
  }

  const agent = agents.find(item => item.id === (agentId || "ceo"));
  if (!agent) return res.status(400).json({ error: "Unknown agentId" });

  const selectedProvider = provider || "gemini";
  if (!["gemini", "openai", "openrouter"].includes(selectedProvider)) {
    return res.status(400).json({ error: "Unknown provider" });
  }

  const task = createTask(agent.id, message, selectedProvider);

  if (task.status === "PENDING_APPROVAL") {
    return res.status(202).json({
      message: "Owner approval required",
      task
    });
  }

  const result = await executeTask(task.id);
  return res.status(201).json({ task: result });
});

app.get("/api/tasks", (_req, res) => {
  res.json({ tasks: getTasks() });
});

app.get("/api/tasks/:id", (req, res) => {
  const task = getTask(req.params.id);
  if (!task) return res.status(404).json({ error: "Task not found" });
  res.json({ task });
});

app.get("/api/audit", (_req, res) => {
  res.json({ entries: getAudit() });
});

app.post("/api/tasks/:id/approve", async (req, res) => {
  if (!process.env.OWNER_APPROVAL_TOKEN) {
    return res.status(503).json({ error: "Owner approval token is not configured" });
  }
  if (!validOwnerToken(req)) {
    return res.status(401).json({ error: "Invalid owner approval token" });
  }

  const task = getTask(req.params.id);
  if (!task) return res.status(404).json({ error: "Task not found" });
  if (task.status !== "PENDING_APPROVAL") {
    return res.status(409).json({ error: "Task is not awaiting approval" });
  }

  task.status = "QUEUED";
  saveTask(task, "OWNER_APPROVED");

  const result = await executeTask(task.id);
  return res.json({ task: result });
});

app.post("/api/tasks/:id/reject", (req, res) => {
  if (!process.env.OWNER_APPROVAL_TOKEN) {
    return res.status(503).json({ error: "Owner approval token is not configured" });
  }
  if (!validOwnerToken(req)) {
    return res.status(401).json({ error: "Invalid owner approval token" });
  }

  const task = getTask(req.params.id);
  if (!task) return res.status(404).json({ error: "Task not found" });
  if (task.status !== "PENDING_APPROVAL") {
    return res.status(409).json({ error: "Task is not awaiting approval" });
  }

  task.status = "REJECTED";
  saveTask(task, "OWNER_REJECTED");
  return res.json({ task });
});

const port = Number(process.env.PORT || 3000);
const host = process.env.HOST || "127.0.0.1";
app.listen(port, host, () => console.log(`NOVATRIX AI API listening on ${host}:${port}`));
