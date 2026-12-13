package com.ainexus.company

import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.Image
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private data class Agent(
    val name: String,
    val roleAr: String,
    val roleEn: String,
    val deptAr: String,
    val deptEn: String
)

private val agents = listOf(
    Agent("CEO Agent", "المدير التنفيذي", "Chief Executive Officer", "القيادة والإدارة", "Leadership"),
    Agent("Strategy Agent", "التخطيط والاستراتيجية", "Strategy Planning", "القيادة والإدارة", "Leadership"),
    Agent("Operations Agent", "إدارة العمليات", "Operations Management", "القيادة والإدارة", "Leadership"),
    Agent("Research Agent", "البحث", "Research", "البحث والتحليل", "Research"),
    Agent("Data Analyst Agent", "تحليل البيانات", "Data Analysis", "البحث والتحليل", "Research"),
    Agent("Intelligence Agent", "جمع المعلومات والتحقق", "Intelligence & Verification", "البحث والتحليل", "Research"),
    Agent("Programmer Agent", "البرمجة", "Programming", "البرمجة والتكنولوجيا", "Technology"),
    Agent("Architect Agent", "هندسة الأنظمة", "System Architecture", "البرمجة والتكنولوجيا", "Technology"),
    Agent("QA Agent", "اختبار ومراقبة الجودة", "Quality Assurance", "البرمجة والتكنولوجيا", "Technology"),
    Agent("Marketing Agent", "التسويق", "Marketing", "التسويق والمبيعات", "Marketing"),
    Agent("Ads Agent", "الإعلانات", "Advertising", "التسويق والمبيعات", "Marketing"),
    Agent("Sales Agent", "المبيعات", "Sales", "التسويق والمبيعات", "Marketing"),
    Agent("Writer Agent", "الكتابة", "Writing", "الإبداع والمحتوى", "Creative"),
    Agent("Designer Agent", "التصميم", "Design", "الإبداع والمحتوى", "Creative"),
    Agent("Video Agent", "إنتاج الفيديو", "Video Production", "الإبداع والمحتوى", "Creative"),
    Agent("Finance Agent", "المالية", "Finance", "المالية وخدمة العملاء", "Finance & Support"),
    Agent("Customer Support Agent", "خدمة العملاء", "Customer Support", "المالية وخدمة العملاء", "Finance & Support"),
    Agent("Business Development Agent", "تطوير الأعمال", "Business Development", "المالية وخدمة العملاء", "Finance & Support")
)

private val departments = listOf(
    "الكل", "القيادة والإدارة", "البحث والتحليل",
    "البرمجة والتكنولوجيا", "التسويق والمبيعات",
    "الإبداع والمحتوى", "المالية وخدمة العملاء"
)

private val navy = Color(0xFF08111F)
private val panel = Color(0xFF111F32)
private val cyan = Color(0xFF42D7E8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { NexusApp() }
    }
}

@Composable
fun NexusApp() {
    var language by remember { mutableStateOf("العربية") }
    var selectedDepartment by remember { mutableStateOf("الكل") }
    var selectedAgent by remember { mutableStateOf<Agent?>(null) }

    val english = language == "English"

    MaterialTheme(
        colorScheme = darkColorScheme(
            background = navy,
            surface = panel,
            primary = cyan,
            onBackground = Color.White,
            onSurface = Color.White
        )
    ) {
        CompositionLocalProvider(
            LocalLayoutDirection provides
                if (english) LayoutDirection.Ltr else LayoutDirection.Rtl
        ) {
            Scaffold(containerColor = navy) { padding ->
                if (selectedAgent == null) {
                    HomeScreen(
                        english = english,
                        language = language,
                        onLanguageChange = { language = it },
                        selectedDepartment = selectedDepartment,
                        onDepartmentChange = { selectedDepartment = it },
                        onAgentClick = { selectedAgent = it },
                        modifier = Modifier.padding(padding)
                    )
                } else {
                    AgentDetailsScreen(
                        agent = selectedAgent!!,
                        english = english,
                        onBack = { selectedAgent = null },
                        modifier = Modifier.padding(padding)
                    )
                }
            }
        }
    }
}

@Composable
private fun HomeScreen(
    english: Boolean,
    language: String,
    onLanguageChange: (String) -> Unit,
    selectedDepartment: String,
    onDepartmentChange: (String) -> Unit,
    onAgentClick: (Agent) -> Unit,
    modifier: Modifier = Modifier
) {
    val visibleAgents = agents.filter {
        selectedDepartment == "الكل" || it.deptAr == selectedDepartment
    }

    LazyColumn(
        modifier = modifier.fillMaxSize().padding(horizontal = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Spacer(Modifier.height(12.dp))
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("NOVATRIX AI", color = cyan, fontSize = 25.sp, fontWeight = FontWeight.Black)
                    Text("INTELLIGENT COMPANY HQ", color = Color.LightGray, fontSize = 10.sp)
                }
                LanguagePicker(language, onLanguageChange)
            }
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = panel),
                shape = RoundedCornerShape(18.dp)
            ) {
                Column(Modifier.fillMaxWidth().padding(8.dp)) {
                    Image(
                        painter = painterResource(id = R.drawable.novatrix_hq),
                        contentDescription = "NOVATRIX AI Headquarters",
                        modifier = Modifier.fillMaxWidth().aspectRatio(16f / 9f),
                        contentScale = ContentScale.Crop
                    )
                    Spacer(Modifier.height(10.dp))
                    Text(
                        if (english) "NOVATRIX AI • HEADQUARTERS" else "المقر الرئيسي • NOVATRIX AI",
                        color = cyan,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    )
                    Text(
                        if (english) "Founder & CEO Headquarters" else "مقر المؤسس والمدير التنفيذي",
                        color = Color.LightGray,
                        fontSize = 12.sp,
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    )
                }
            }
        }

        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = panel),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(Modifier.fillMaxWidth().padding(14.dp)) {
                    Text(
                        if (english) "Company overview" else "نظرة عامة على الشركة",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )
                    Spacer(Modifier.height(10.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                        StatCard("18", if (english) "Agents" else "موظف", Modifier.weight(1f))
                        StatCard("06", if (english) "Departments" else "أقسام", Modifier.weight(1f))
                        StatCard("02", if (english) "Languages" else "لغات", Modifier.weight(1f))
                    }
                }
            }
        }

        item {
            Text(
                if (english) "Explore departments" else "استكشف أقسام الشركة",
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                if (english) "Select a department to view its team"
                else "اضغط على أي قسم لعرض الموظفين التابعين له",
                color = Color.LightGray,
                fontSize = 12.sp
            )
            Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                departments.drop(1).chunked(2).forEach { group ->
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(7.dp)
                    ) {
                        group.forEach { department ->
                            val label = if (english) {
                                when (department) {
                                    "القيادة والإدارة" -> "Leadership"
                                    "البحث والتحليل" -> "Research"
                                    "البرمجة والتكنولوجيا" -> "Technology"
                                    "التسويق والمبيعات" -> "Marketing"
                                    "الإبداع والمحتوى" -> "Creative"
                                    else -> "Finance & Support"
                                }
                            } else department

                            FilterChip(
                                selected = selectedDepartment == department,
                                onClick = {
                                    onDepartmentChange(
                                        if (selectedDepartment == department) "الكل" else department
                                    )
                                },
                                label = { Text(label, fontSize = 11.sp) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                        if (group.size == 1) Spacer(Modifier.weight(1f))
                    }
                }
                FilterChip(
                    selected = selectedDepartment == "الكل",
                    onClick = { onDepartmentChange("الكل") },
                    label = { Text(if (english) "All departments" else "جميع الأقسام") }
                )
            }
        }

        item {
            Text(
                if (english) "Team members (${visibleAgents.size})"
                else "موظفو القسم (${visibleAgents.size})",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }

        items(visibleAgents) { agent ->
            AgentCard(agent, english) { onAgentClick(agent) }
        }

        item {
            Text(
                "NOVATRIX AI • Founder & CEO",
                color = Color.LightGray,
                fontSize = 11.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().padding(vertical = 18.dp)
            )
        }
    }
}
@Composable
private fun AgentCard(
    agent: Agent,
    english: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = panel),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            Modifier.fillMaxWidth().padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                Modifier.size(44.dp).background(Color(0xFF17394B), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text("AI", color = cyan, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(
                    if (english) agent.roleEn else agent.roleAr,
                    fontWeight = FontWeight.Bold
                )
                Text(agent.name, color = Color.LightGray, fontSize = 12.sp)
                Text(
                    if (english) agent.deptEn else agent.deptAr,
                    color = cyan,
                    fontSize = 11.sp
                )
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    if (english) "Ready" else "جاهز",
                    color = Color(0xFF6CE0A0),
                    fontSize = 11.sp
                )
                Text("›", color = cyan, fontSize = 24.sp)
            }
        }
    }
}

@Composable
private fun AgentDetailsScreen(
    agent: Agent,
    english: Boolean,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    var taskInput by remember(agent.name) { mutableStateOf("") }
    val tasks: SnapshotStateList<String> = remember(agent.name) { mutableStateListOf() }

    Column(
        modifier.fillMaxSize().padding(16.dp)
    ) {
        TextButton(onClick = onBack) {
            Text(if (english) "← Back to dashboard" else "→ الرجوع إلى لوحة الشركة", color = cyan)
        }

        Spacer(Modifier.height(12.dp))

        Card(
            colors = CardDefaults.cardColors(containerColor = panel),
            shape = RoundedCornerShape(20.dp)
        ) {
            Column(Modifier.fillMaxWidth().padding(20.dp)) {
                Text("AI NEXUS", color = cyan, fontSize = 13.sp)
                Spacer(Modifier.height(10.dp))
                Text(
                    if (english) agent.roleEn else agent.roleAr,
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(agent.name, color = Color.LightGray)
                Spacer(Modifier.height(10.dp))
                Text(
                    if (english) agent.deptEn else agent.deptAr,
                    color = cyan
                )
                Spacer(Modifier.height(14.dp))
                Text(
                    if (english) "Agent workspace" else "مساحة عمل الوكيل",
                    fontWeight = FontWeight.Bold
                )
                Text(
                    if (english)
                        "This page is dedicated to this agent and its responsibilities."
                    else
                        "هذه الصفحة مخصصة لهذا الوكيل ولمهامه ومسؤولياته.",
                    color = Color.LightGray
                )
            }
        }

        Spacer(Modifier.height(20.dp))

        Text(
            if (english) "Create a task" else "إنشاء مهمة",
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = taskInput,
            onValueChange = { taskInput = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text(if (english) "Task description" else "وصف المهمة") },
            placeholder = { Text(if (english) "Enter a new task" else "اكتب المهمة هنا") },
            singleLine = false
        )

        Spacer(Modifier.height(8.dp))

        Button(
            onClick = {
                if (taskInput.isNotBlank()) {
                    tasks.add(taskInput.trim())
                    taskInput = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (english) "Add task" else "إضافة المهمة")
        }

        Spacer(Modifier.height(18.dp))

        Text(
            if (english) "Tasks (${tasks.size})" else "المهام (${tasks.size})",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        if (tasks.isEmpty()) {
            Text(
                if (english) "No tasks created yet" else "لم تتم إضافة أي مهمة بعد",
                color = Color.LightGray
            )
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(tasks) { task ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = panel),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(Modifier.padding(14.dp)) {
                            Text(task)
                            Text(
                                if (english) "Created • Not executed yet"
                                else "تم الإنشاء • لم تنفذ بعد",
                                color = cyan,
                                fontSize = 11.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StatCard(value: String, label: String, modifier: Modifier = Modifier) {
    Card(
        modifier,
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1A3046)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            Modifier.fillMaxWidth().padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(value, color = cyan, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text(label, color = Color.LightGray, fontSize = 10.sp)
        }
    }
}

@Composable
private fun LanguagePicker(current: String, onChange: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    Box {
        TextButton(onClick = { expanded = true }) {
            Text(current, color = cyan)
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            listOf("العربية", "English").forEach {
                DropdownMenuItem(
                    text = { Text(it) },
                    onClick = {
                        onChange(it)
                        expanded = false
                    }
                )
            }
        }
    }
}
