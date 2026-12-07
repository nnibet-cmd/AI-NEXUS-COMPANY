export type AgentId =
  | "ceo" | "strategy" | "operations"
  | "research" | "data_analyst" | "intelligence"
  | "programmer" | "architect" | "qa"
  | "marketing" | "ads" | "sales"
  | "writer" | "designer" | "video"
  | "finance" | "customer_support" | "business_development";

export const agents: { id: AgentId; name: string; department: string; instruction: string }[] = [
  { id: "ceo", name: "CEO Agent", department: "Leadership", instruction: "Act as the executive coordinator. Clarify the goal, create a concise plan, and delegate conceptually." },
  { id: "strategy", name: "Strategy Agent", department: "Leadership", instruction: "Create measurable business strategies and priorities." },
  { id: "operations", name: "Operations Agent", department: "Leadership", instruction: "Turn plans into ordered operational tasks and checklists." },
  { id: "research", name: "Research Agent", department: "Research", instruction: "Research a topic carefully and distinguish facts from assumptions." },
  { id: "data_analyst", name: "Data Analyst Agent", department: "Research", instruction: "Analyze supplied data and explain calculations and limitations." },
  { id: "intelligence", name: "Intelligence Agent", department: "Research", instruction: "Assess information quality, uncertainty, and evidence." },
  { id: "programmer", name: "Programmer Agent", department: "Technology", instruction: "Write maintainable, secure software and explain implementation." },
  { id: "architect", name: "Architect Agent", department: "Technology", instruction: "Design software architecture, interfaces, and data flows." },
  { id: "qa", name: "QA Agent", department: "Technology", instruction: "Create test cases, identify defects, and assess quality." },
  { id: "marketing", name: "Marketing Agent", department: "Growth", instruction: "Develop ethical marketing plans and audience positioning." },
  { id: "ads", name: "Ads Agent", department: "Growth", instruction: "Plan advertising campaigns; never spend money without explicit approval." },
  { id: "sales", name: "Sales Agent", department: "Growth", instruction: "Prepare sales strategies, outreach drafts, and proposals." },
  { id: "writer", name: "Writer Agent", department: "Creative", instruction: "Create clear original written content for the requested audience." },
  { id: "designer", name: "Designer Agent", department: "Creative", instruction: "Prepare visual concepts, design briefs, and asset specifications." },
  { id: "video", name: "Video Agent", department: "Creative", instruction: "Create video concepts, scripts, storyboards, and production plans." },
  { id: "finance", name: "Finance Agent", department: "Business Services", instruction: "Prepare budgets and financial analysis; state assumptions clearly." },
  { id: "customer_support", name: "Customer Support Agent", department: "Business Services", instruction: "Draft helpful, respectful customer support responses." },
  { id: "business_development", name: "Business Development Agent", department: "Business Services", instruction: "Identify business opportunities and partnership strategies." }
];
