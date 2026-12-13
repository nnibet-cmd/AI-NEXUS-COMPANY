package com.ainexus.company

import io.github.sceneview.SceneView
import io.github.sceneview.math.Position
import io.github.sceneview.math.Size

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val navy = Color(0xFF071321)
private val panel = Color(0xEE10243A)
private val cyan = Color(0xFF42D7E8)

private data class Agent(
    val name: String,
    val ar: String,
    val en: String,
    val dept: String
)

private val departments = listOf(
    "القيادة والإدارة",
    "البحث والتحليل",
    "البرمجة والتكنولوجيا",
    "التسويق والمبيعات",
    "الإبداع والمحتوى",
    "المالية وخدمة العملاء"
)

private val agents = listOf(
    Agent("CEO Agent", "المدير التنفيذي", "Chief Executive Officer", departments[0]),
    Agent("Strategy Agent", "التخطيط والاستراتيجية", "Strategy Planning", departments[0]),
    Agent("Operations Agent", "إدارة العمليات", "Operations Management", departments[0]),
    Agent("Research Agent", "البحث", "Research", departments[1]),
    Agent("Data Analyst Agent", "تحليل البيانات", "Data Analysis", departments[1]),
    Agent("Intelligence Agent", "جمع المعلومات والتحقق", "Intelligence & Verification", departments[1]),
    Agent("Programmer Agent", "البرمجة", "Programming", departments[2]),
    Agent("Architect Agent", "هندسة الأنظمة", "System Architecture", departments[2]),
    Agent("QA Agent", "اختبار الجودة", "Quality Assurance", departments[2]),
    Agent("Marketing Agent", "التسويق", "Marketing", departments[3]),
    Agent("Ads Agent", "الإعلانات", "Advertising", departments[3]),
    Agent("Sales Agent", "المبيعات", "Sales", departments[3]),
    Agent("Writer Agent", "الكتابة", "Writing", departments[4]),
    Agent("Designer Agent", "التصميم", "Design", departments[4]),
    Agent("Video Agent", "إنتاج الفيديو", "Video Production", departments[4]),
    Agent("Finance Agent", "المالية", "Finance", departments[5]),
    Agent("Customer Support Agent", "خدمة العملاء", "Customer Support", departments[5]),
    Agent("Business Development Agent", "تطوير الأعمال", "Business Development", departments[5])
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { NovatrixHQ() }
    }
}

@Composable
private fun NovatrixHQ() {
    var english by remember { mutableStateOf(false) }
    var selectedDepartment by remember { mutableStateOf<String?>(null) }
    var selectedAgent by remember { mutableStateOf<Agent?>(null) }

    MaterialTheme(
        colorScheme = darkColorScheme(
            background = navy,
            surface = panel,
            primary = cyan
        )
    ) {
        BoxWithConstraints(
            Modifier.fillMaxSize().background(navy)
        ) {
            Novatrix3DScene(Modifier.fillMaxSize())

            Box(
                Modifier.fillMaxSize().background(Color(0x3305101D))
            )

            if (selectedAgent == null && selectedDepartment == null) {
                Column(
                    Modifier.align(Alignment.TopCenter)
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                "NOVATRIX AI",
                                color = cyan,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Black
                            )
                            Text(
                                "3D COMPANY HEADQUARTERS",
                                color = Color.White,
                                fontSize = 9.sp
                            )
                        }
                        TextButton(onClick = { english = !english }) {
                            Text(
                                if (english) "العربية" else "ENGLISH",
                                color = cyan
                            )
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    Surface(
                        color = Color(0xCC071321),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Text(
                            if (english) "TAP A BUILDING TO ENTER" else "اضغط على مبنى للدخول إليه",
                            color = Color.White,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 9.dp)
                        )
                    }
                }

                // نقاط دخول الأقسام فوق صورة المقر
                HQHotspot(
                    "01",
                    if (english) "LEADERSHIP" else "القيادة",
                    Modifier.align(Alignment.CenterStart)
                        .offset(x = maxWidth * 0.04f, y = maxHeight * -0.08f)
                ) { selectedDepartment = departments[0] }

                HQHotspot(
                    "02",
                    if (english) "RESEARCH" else "البحث",
                    Modifier.align(Alignment.CenterStart)
                        .offset(x = maxWidth * 0.04f, y = maxHeight * 0.12f)
                ) { selectedDepartment = departments[1] }

                HQHotspot(
                    "03",
                    if (english) "TECHNOLOGY" else "التكنولوجيا",
                    Modifier.align(Alignment.CenterEnd)
                        .offset(x = maxWidth * -0.04f, y = maxHeight * -0.13f)
                ) { selectedDepartment = departments[2] }

                HQHotspot(
                    "04",
                    if (english) "MARKETING" else "التسويق",
                    Modifier.align(Alignment.CenterEnd)
                        .offset(x = maxWidth * -0.04f, y = maxHeight * 0.06f)
                ) { selectedDepartment = departments[3] }

                HQHotspot(
                    "05",
                    if (english) "CREATIVE" else "الإبداع",
                    Modifier.align(Alignment.BottomStart)
                        .offset(x = maxWidth * 0.04f, y = maxHeight * -0.24f)
                ) { selectedDepartment = departments[4] }

                HQHotspot(
                    "06",
                    if (english) "FINANCE" else "المالية",
                    Modifier.align(Alignment.BottomEnd)
                        .offset(x = maxWidth * -0.04f, y = maxHeight * -0.24f)
                ) { selectedDepartment = departments[5] }

                Surface(
                    color = Color(0xDD071321),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.align(Alignment.BottomCenter)
                        .fillMaxWidth().padding(12.dp)
                ) {
                    Row(
                        Modifier.padding(13.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        SmallStat("18", if (english) "AGENTS" else "موظف")
                        SmallStat("06", if (english) "DEPARTMENTS" else "أقسام")
                        SmallStat("02", if (english) "LANGUAGES" else "لغات")
                    }
                }
            }

            if (selectedDepartment != null && selectedAgent == null) {
                val team = agents.filter { it.dept == selectedDepartment }

                Surface(
                    color = panel,
                    shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
                    modifier = Modifier.align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .heightIn(max = maxHeight * 0.72f)
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Row(
                            Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                if (english) selectedDepartment!!.uppercase()
                                else selectedDepartment!!,
                                color = cyan,
                                fontWeight = FontWeight.Bold,
                                fontSize = 17.sp,
                                modifier = Modifier.weight(1f)
                            )
                            TextButton(onClick = { selectedDepartment = null }) {
                                Text(if (english) "BACK TO HQ" else "العودة للمقر", color = cyan)
                            }
                        }

                        Text(
                            if (english) "DEPARTMENT TEAM • ${team.size} AGENTS"
                            else "فريق القسم • ${team.size} موظفين",
                            color = Color.LightGray,
                            fontSize = 11.sp
                        )

                        Spacer(Modifier.height(10.dp))

                        LazyColumn(
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            items(team) { agent ->
                                Surface(
                                    color = Color(0xFF1A344B),
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier.fillMaxWidth()
                                        .clickable { selectedAgent = agent }
                                ) {
                                    Row(
                                        Modifier.padding(13.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text("AI", color = cyan, fontWeight = FontWeight.Black)
                                        Spacer(Modifier.width(12.dp))
                                        Column(Modifier.weight(1f)) {
                                            Text(
                                                if (english) agent.en else agent.ar,
                                                color = Color.White,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Text(agent.name, color = Color.LightGray, fontSize = 11.sp)
                                        }
                                        Text("›", color = cyan, fontSize = 25.sp)
                                    }
                                }
                            }
                        }
                    }
                }
            }

            if (selectedAgent != null) {
                AgentWorkspace(
                    agent = selectedAgent!!,
                    english = english,
                    onBack = { selectedAgent = null }
                )
            }
        }
    }
}


@Composable
private fun Novatrix3DScene(modifier: Modifier = Modifier) {
    SceneView(
        modifier = modifier,
        autoFitContent = true
    ) {
        CubeNode(
            size = Size(x = 4f, y = 0.15f, z = 3.5f),
            position = Position(x = 0f, y = -1f, z = 0f)
        )
        CubeNode(
            size = Size(x = 2.4f, y = 1.8f, z = 1.8f),
            position = Position(x = 0f, y = 0f, z = 0f)
        )
        CubeNode(
            size = Size(x = 0.7f, y = 2.5f, z = 1.8f),
            position = Position(x = -1.5f, y = 0.35f, z = 0f)
        )
        CubeNode(
            size = Size(x = 0.7f, y = 2.5f, z = 1.8f),
            position = Position(x = 1.5f, y = 0.35f, z = 0f)
        )
        CubeNode(
            size = Size(x = 1.2f, y = 0.35f, z = 2.1f),
            position = Position(x = 0f, y = 1.05f, z = 0f)
        )
        CubeNode(
            size = Size(x = 0.12f, y = 1.2f, z = 0.12f),
            position = Position(x = 0f, y = 1.8f, z = 0f)
        )
    }
}

@Composable
private fun HQHotspot(
    number: String,
    label: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        color = Color(0xDD09243A),
        contentColor = Color.White,
        shape = RoundedCornerShape(13.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, cyan),
        modifier = modifier.widthIn(min = 104.dp)
            .clickable { onClick() }
    ) {
        Column(
            Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(number, color = cyan, fontSize = 10.sp, fontWeight = FontWeight.Bold)
            Text(label, fontSize = 11.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun SmallStat(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, color = cyan, fontSize = 20.sp, fontWeight = FontWeight.Black)
        Text(label, color = Color.White, fontSize = 9.sp)
    }
}

@Composable
private fun BoxScope.AgentWorkspace(
    agent: Agent,
    english: Boolean,
    onBack: () -> Unit
) {
    var taskInput by remember(agent.name) { mutableStateOf("") }
    val tasks = remember(agent.name) { mutableStateListOf<String>() }

    Surface(
        color = panel,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        modifier = Modifier.align(Alignment.BottomCenter)
            .fillMaxWidth()
            .heightIn(min = 400.dp, max = 650.dp)
    ) {
        Column(Modifier.padding(18.dp)) {
            TextButton(onClick = onBack) {
                Text(if (english) "← BACK TO DEPARTMENT" else "→ الرجوع للقسم", color = cyan)
            }

            Text("NOVATRIX AI", color = cyan, fontWeight = FontWeight.Black)
            Spacer(Modifier.height(8.dp))

            Text(
                if (english) agent.en else agent.ar,
                color = Color.White,
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold
            )
            Text(agent.name, color = Color.LightGray)
            Text(agent.dept, color = cyan, fontSize = 12.sp)

            Spacer(Modifier.height(20.dp))
            Text(
                if (english) "WORKSPACE" else "مساحة عمل الموظف",
                color = Color.White,
                fontWeight = FontWeight.Bold
            )

            OutlinedTextField(
                value = taskInput,
                onValueChange = { taskInput = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text(if (english) "Task description" else "وصف المهمة") }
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
                Text(if (english) "ADD TASK" else "إضافة المهمة")
            }

            Text(
                if (english) "TASKS (${tasks.size})" else "المهام (${tasks.size})",
                color = cyan,
                modifier = Modifier.padding(top = 14.dp)
            )

            LazyColumn(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                items(tasks) { task ->
                    Surface(
                        color = Color(0xFF1A344B),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(Modifier.padding(12.dp)) {
                            Text(task, color = Color.White)
                            Text(
                                if (english) "Created • Not executed yet"
                                else "تم الإنشاء • لم تنفذ بعد",
                                color = cyan,
                                fontSize = 10.sp
                            )
                        }
                    }
                }
            }
        }
    }
}
