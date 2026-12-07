import "dotenv/config";
import express from "express";
import cors from "cors";
import helmet from "helmet";
import rateLimit from "express-rate-limit";
import { agents, type AgentId } from "./agents.js";
import { generateWithProvider } from "./providers.js";

const app = express();
app.use(helmet());
app.use(cors({ origin: process.env.CORS_ORIGIN || "*" }));
app.use(express.json({ limit: "1mb" }));
app.use(rateLimit({ windowMs: 60_000, limit: 30 }));

app.get("/health", (_req, res) => res.json({ status: "ok", service: "AI NEXUS API" }));
app.get("/api/agents", (_req, res) => res.json({ agents }));

app.post("/api/chat", async (req, res) => {
  try {
    const { message, agentId, provider } = req.body as {
      message?: string; agentId?: AgentId; provider?: "gemini" | "openai";
    };
    if (!message || typeof message !== "string" || message.length > 12000) {
      return res.status(400).json({ error: "message is required and must be under 12000 characters" });
    }
    const agent = agents.find(a => a.id === (agentId || "ceo"));
    if (!agent) return res.status(400).json({ error: "Unknown agentId" });
    const selectedProvider = provider || "gemini";
    const answer = await generateWithProvider(
      selectedProvider,
      `${agent.instruction}\nRespond in the same language as the user. Be accurate; do not claim actions you did not perform.`,
      message
    );
    return res.json({ agentId: agent.id, provider: selectedProvider, answer });
  } catch (error) {
    const message = error instanceof Error ? error.message : "Unexpected server error";
    return res.status(502).json({ error: message });
  }
});

const port = Number(process.env.PORT || 3000);
app.listen(port, () => console.log(`AI NEXUS API listening on ${port}`));
