import fs from "node:fs";
import path from "node:path";
import { randomUUID } from "node:crypto";
import type { AgentId } from "./agents.js";

export type TaskStatus =
  | "PENDING_APPROVAL"
  | "QUEUED"
  | "RUNNING"
  | "COMPLETED"
  | "FAILED"
  | "REJECTED";

export type TaskProvider = "gemini" | "openai" | "openrouter";

export interface Task {
  id: string;
  agentId: AgentId;
  message: string;
  provider: TaskProvider;
  status: TaskStatus;
  approvalRequired: boolean;
  parentTaskId?: string;
  taskType?: "CEO_ORCHESTRATION";
  retryCount?: number;
  attemptedAgents?: AgentId[];
  attemptedProviders?: TaskProvider[];
  priority?: number;
  dependsOn?: string[];
  waitingReason?: string;
  planOrder?: number;
  expectedOutput?: string;
  acceptanceCriteria?: string[];
  qualityScore?: number;
  qualityPassed?: boolean;
  qualityReview?: string;
  planSummary?: string;
  ceoDecision?: "SUCCESS" | "PARTIAL_FAILURE" | "BLOCKED" | "FAILED";
  ceoDecisionReason?: string;
  ceoDecisionAt?: string;

  result?: string;
  error?: string;
  createdAt: string;
  updatedAt: string;
}

interface AuditEntry {
  id: string;
  taskId: string;
  action: string;
  timestamp: string;
  details?: string;
}

interface Store {
  tasks: Task[];
  audit: AuditEntry[];
}

const dataDir = path.resolve(process.env.DATA_DIR || "./data");
const storeFile = path.join(dataDir, "store.json");

fs.mkdirSync(dataDir, { recursive: true });

function readStore(): Store {
  if (!fs.existsSync(storeFile)) {
    return { tasks: [], audit: [] };
  }
  return JSON.parse(fs.readFileSync(storeFile, "utf8")) as Store;
}

function writeStore(store: Store): void {
  const tempFile = `${storeFile}.tmp`;
  fs.writeFileSync(tempFile, JSON.stringify(store, null, 2), {
    mode: 0o600
  });
  fs.renameSync(tempFile, storeFile);
}

export function addAudit(
  store: Store,
  taskId: string,
  action: string,
  details?: string
): void {
  store.audit.push({
    id: randomUUID(),
    taskId,
    action,
    timestamp: new Date().toISOString(),
    details
  });
}

export function saveTask(task: Task, action: string, details?: string): void {
  const store = readStore();
  const index = store.tasks.findIndex(item => item.id === task.id);

  task.updatedAt = new Date().toISOString();

  if (index < 0) {
    store.tasks.push(task);
  } else {
    store.tasks[index] = task;
  }

  addAudit(store, task.id, action, details);
  writeStore(store);
}

export function getTask(id: string): Task | undefined {
  return readStore().tasks.find(task => task.id === id);
}

export function getTasks(): Task[] {
  return readStore().tasks.sort(
    (a, b) => b.createdAt.localeCompare(a.createdAt)
  );
}

export function getAudit(): AuditEntry[] {
  return readStore().audit.slice(-500).reverse();
}

export function createTask(
  agentId: AgentId,
  message: string,
  provider: TaskProvider
): Task {
  const sensitiveWords =
    /شراء|ادفع|دفع|تحويل|استثمار|ميزانية|إنفاق|صرف|حساب بنكي|كلمة المرور|بيانات شخصية|حذف|نشر إعلان|إطلاق حملة|عقد|توقيع|payment|purchase|transfer|invest|budget|spend|delete|password|credentials|customer data|publish|campaign|contract|invoice|refund/i;

  const approvalRequired =
    agentId === "finance" ||
    agentId === "ads" ||
    sensitiveWords.test(message);

  const now = new Date().toISOString();

  const task: Task = {
    id: randomUUID(),
    agentId,
    message,
    provider,
    status: approvalRequired ? "PENDING_APPROVAL" : "QUEUED",
    approvalRequired,
    retryCount: 0,
    attemptedAgents: [agentId],
    attemptedProviders: [],
    createdAt: now,
    updatedAt: now
  };

  saveTask(
    task,
    "TASK_CREATED",
    approvalRequired ? "Waiting for owner approval" : "Queued for automatic execution"
  );

  return task;
}
