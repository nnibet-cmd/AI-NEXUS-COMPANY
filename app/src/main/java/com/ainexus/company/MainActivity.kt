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
    var showCEO by remember { mutableStateOf(false) }
    var insideHQ by remember { mutableStateOf(false) }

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
            if (insideHQ) {
                NovatrixInteriorScene(Modifier.fillMaxSize())
            } else {
                Novatrix3DScene(Modifier.fillMaxSize())
            }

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
                        Column(horizontalAlignment = Alignment.End) {
                            TextButton(onClick = { english = !english }) {
                                Text(
                                    if (english) "العربية" else "ENGLISH",
                                    color = cyan
                                )
                            }
                            TextButton(onClick = { showCEO = true }) {
                                Text(
                                    if (english) "CEO CONTROL" else "لوحة المدير",
                                    color = cyan,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    Surface(
                        color = Color(0xCC071321),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Text(
                            if (insideHQ) {
                                if (english) "EXIT THE BUILDING" else "الخروج من الشركة"
                            } else {
                                if (english) "ENTER NOVATRIX HQ" else "ادخل إلى مقر الشركة"
                            },
                            color = Color.White,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier
                                .clickable { insideHQ = !insideHQ }
                                .padding(horizontal = 16.dp, vertical = 9.dp)
                        )
                    }
                }

                // نقاط دخول الأقسام فوق صورة المقر
                HQHotspot(
                    "01",
                    if (english) "LEADERSHIP" else "القيادة",
                    if (english) "Executive • 3 agents" else "الإدارة والاستراتيجية • 3 موظفين",
                    Modifier.align(Alignment.CenterStart)
                        .offset(x = maxWidth * 0.04f, y = maxHeight * -0.08f)
                ) { selectedDepartment = departments[0] }

                HQHotspot(
                    "02",
                    if (english) "RESEARCH" else "البحث",
                    if (english) "Analysis • 3 agents" else "التحليل والمعلومات • 3 موظفين",
                    Modifier.align(Alignment.CenterStart)
                        .offset(x = maxWidth * 0.04f, y = maxHeight * 0.12f)
                ) { selectedDepartment = departments[1] }

                HQHotspot(
                    "03",
                    if (english) "TECHNOLOGY" else "التكنولوجيا",
                    if (english) "Engineering • 3 agents" else "البرمجة والهندسة • 3 موظفين",
                    Modifier.align(Alignment.CenterEnd)
                        .offset(x = maxWidth * -0.04f, y = maxHeight * -0.13f)
                ) { selectedDepartment = departments[2] }

                HQHotspot(
                    "04",
                    if (english) "MARKETING" else "التسويق",
                    if (english) "Growth • 3 agents" else "النمو والمبيعات • 3 موظفين",
                    Modifier.align(Alignment.CenterEnd)
                        .offset(x = maxWidth * -0.04f, y = maxHeight * 0.06f)
                ) { selectedDepartment = departments[3] }

                HQHotspot(
                    "05",
                    if (english) "CREATIVE" else "الإبداع",
                    if (english) "Media • 3 agents" else "التصميم والمحتوى • 3 موظفين",
                    Modifier.align(Alignment.BottomStart)
                        .offset(x = maxWidth * 0.04f, y = maxHeight * -0.24f)
                ) { selectedDepartment = departments[4] }

                HQHotspot(
                    "06",
                    if (english) "FINANCE" else "المالية",
                    if (english) "Finance • 3 agents" else "المالية وخدمة العملاء • 3 موظفين",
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

            if (showCEO && selectedAgent == null && selectedDepartment == null) {
                Surface(
                    color = Color(0xF2071321),
                    modifier = Modifier.fillMaxSize()
                ) {
                    Column(
                        Modifier.fillMaxSize().padding(18.dp)
                    ) {
                        Row(
                            Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(Modifier.weight(1f)) {
                                Text(
                                    if (english) "CEO CONTROL CENTER" else "لوحة تحكم المدير العام",
                                    color = cyan,
                                    fontSize = 19.sp,
                                    fontWeight = FontWeight.Black
                                )
                                Text(
                                    "FOUNDER & CEO • NOVATRIX AI",
                                    color = Color.LightGray,
                                    fontSize = 10.sp
                                )
                            }
                            TextButton(onClick = { showCEO = false }) {
                                Text(if (english) "CLOSE" else "إغلاق", color = cyan)
                            }
                        }

                        Spacer(Modifier.height(18.dp))

                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Surface(
                                color = panel,
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Column(Modifier.padding(12.dp)) {
                                    Text("${agents.size}", color = cyan, fontSize = 25.sp, fontWeight = FontWeight.Black)
                                    Text(if (english) "AI AGENTS" else "موظف AI", color = Color.White, fontSize = 11.sp)
                                }
                            }
                            Surface(
                                color = panel,
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Column(Modifier.padding(12.dp)) {
                                    Text("${departments.size}", color = cyan, fontSize = 25.sp, fontWeight = FontWeight.Black)
                                    Text(if (english) "DEPARTMENTS" else "الأقسام", color = Color.White, fontSize = 11.sp)
                                }
                            }
                        }

                        Spacer(Modifier.height(20.dp))

                        Text(
                            if (english) "DEPARTMENT OVERVIEW" else "نظرة عامة على الأقسام",
                            color = cyan,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                        Spacer(Modifier.height(8.dp))

                        departments.forEachIndexed { index, department ->
                            Surface(
                                color = Color(0xFF142A3D),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp)
                            ) {
                                Row(
                                    Modifier.padding(11.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text("0${index + 1}", color = cyan, fontWeight = FontWeight.Bold)
                                    Spacer(Modifier.width(12.dp))
                                    Column(Modifier.weight(1f)) {
                                        Text(
                                            if (english) department.uppercase() else department,
                                            color = Color.White,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 12.sp
                                        )
                                        Text(
                                            if (english) "${agents.count { it.dept == department }} agents"
                                            else "${agents.count { it.dept == department }} موظفين",
                                            color = Color.LightGray,
                                            fontSize = 10.sp
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(Modifier.height(12.dp))

                        Surface(
                            color = Color(0xFF142A3D),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(Modifier.padding(13.dp)) {
                                Text(
                                    if (english) "SYSTEM GOVERNANCE" else "حوكمة النظام",
                                    color = cyan,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(Modifier.height(7.dp))
                                Text(
                                    if (english) "AI providers: Not connected yet"
                                    else "مزودو الذكاء الاصطناعي: غير مربوطين حالياً",
                                    color = Color.White,
                                    fontSize = 11.sp
                                )
                                Text(
                                    if (english) "Sensitive decisions require CEO approval"
                                    else "القرارات الحساسة والمالية تتطلب موافقتك",
                                    color = Color.LightGray,
                                    fontSize = 11.sp
                                )
                            }
                        }
                    }
                }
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
        val dark = remember(materialLoader) {
            materialLoader.createColorInstance(
                androidx.compose.ui.graphics.Color(0xFF071321),
                metallic = 0.25f, roughness = 0.4f
            )
        }
        val blue = remember(materialLoader) {
            materialLoader.createColorInstance(
                androidx.compose.ui.graphics.Color(0xFF123B5A),
                metallic = 0.3f, roughness = 0.35f
            )
        }
        val cyanMat = remember(materialLoader) {
            materialLoader.createColorInstance(
                androidx.compose.ui.graphics.Color(0xFF20CBE0),
                metallic = 0.15f, roughness = 0.25f
            )
        }
        val floor = remember(materialLoader) {
            materialLoader.createColorInstance(
                androidx.compose.ui.graphics.Color(0xFF0A1726),
                metallic = 0f, roughness = 0.8f
            )
        }

        CubeNode(
            size = Size(x = 7.5f, y = 0.18f, z = 5.5f),
            position = Position(x = 0f, y = -1.25f, z = 0f),
            materialInstance = floor
        )
        CubeNode(
            size = Size(x = 2.7f, y = 2.8f, z = 2.2f),
            position = Position(x = 0f, y = 0.05f, z = 0f),
            materialInstance = dark
        )
        CubeNode(
            size = Size(x = 1.55f, y = 2.15f, z = 2f),
            position = Position(x = -2.05f, y = -0.25f, z = 0f),
            materialInstance = blue
        )
        CubeNode(
            size = Size(x = 1.55f, y = 2.15f, z = 2f),
            position = Position(x = 2.05f, y = -0.25f, z = 0f),
            materialInstance = blue
        )
        CubeNode(
            size = Size(x = 2.15f, y = 1.65f, z = 0.06f),
            position = Position(x = 0f, y = 0.12f, z = 1.14f),
            materialInstance = cyanMat
        )
        CubeNode(
            size = Size(x = 0.09f, y = 2.55f, z = 0.09f),
            position = Position(x = -1.25f, y = 0.05f, z = 1.12f),
            materialInstance = cyanMat
        )
        CubeNode(
            size = Size(x = 0.09f, y = 2.55f, z = 0.09f),
            position = Position(x = 1.25f, y = 0.05f, z = 1.12f),
            materialInstance = cyanMat
        )
        CubeNode(
            size = Size(x = 1.5f, y = 0.12f, z = 2.3f),
            position = Position(x = 0f, y = 1.52f, z = 0f),
            materialInstance = blue
        )
        CubeNode(
            size = Size(x = 0.12f, y = 0.65f, z = 0.12f),
            position = Position(x = 0f, y = 1.9f, z = 0f),
            materialInstance = cyanMat
        )

        // Glass facade and floor divisions
        CubeNode(size = Size(x = 2.62f, y = 0.10f, z = 0.12f), position = Position(x = 0f, y = -0.55f, z = 1.16f), materialInstance = blue)
        CubeNode(size = Size(x = 2.62f, y = 0.10f, z = 0.12f), position = Position(x = 0f, y = 0.42f, z = 1.16f), materialInstance = blue)
        CubeNode(size = Size(x = 2.62f, y = 0.10f, z = 0.12f), position = Position(x = 0f, y = 1.12f, z = 1.16f), materialInstance = blue)
        CubeNode(size = Size(x = 0.10f, y = 2.45f, z = 0.13f), position = Position(x = -0.82f, y = 0.05f, z = 1.17f), materialInstance = cyanMat)
        CubeNode(size = Size(x = 0.10f, y = 2.45f, z = 0.13f), position = Position(x = 0.82f, y = 0.05f, z = 1.17f), materialInstance = cyanMat)

        // Side wing windows and roof ledges
        CubeNode(size = Size(x = 1.28f, y = 1.45f, z = 0.08f), position = Position(x = -2.05f, y = -0.20f, z = 1.04f), materialInstance = cyanMat)
        CubeNode(size = Size(x = 1.28f, y = 1.45f, z = 0.08f), position = Position(x = 2.05f, y = -0.20f, z = 1.04f), materialInstance = cyanMat)
        CubeNode(size = Size(x = 1.72f, y = 0.14f, z = 2.22f), position = Position(x = -2.05f, y = 0.88f, z = 0f), materialInstance = dark)
        CubeNode(size = Size(x = 1.72f, y = 0.14f, z = 2.22f), position = Position(x = 2.05f, y = 0.88f, z = 0f), materialInstance = dark)

        // Main entrance canopy, pillars and steps
        CubeNode(size = Size(x = 1.55f, y = 0.16f, z = 0.72f), position = Position(x = 0f, y = -1.02f, z = 1.43f), materialInstance = blue)
        CubeNode(size = Size(x = 0.12f, y = 0.62f, z = 0.14f), position = Position(x = -0.66f, y = -1.30f, z = 1.65f), materialInstance = cyanMat)
        CubeNode(size = Size(x = 0.12f, y = 0.62f, z = 0.14f), position = Position(x = 0.66f, y = -1.30f, z = 1.65f), materialInstance = cyanMat)
        CubeNode(size = Size(x = 1.85f, y = 0.12f, z = 0.58f), position = Position(x = 0f, y = -1.34f, z = 1.55f), materialInstance = blue)
        CubeNode(size = Size(x = 2.9f, y = 0.08f, z = 2.45f), position = Position(x = 0f, y = 1.02f, z = 0f), materialInstance = dark)

        // Grand entrance stairs
        CubeNode(size = Size(x = 1.95f, y = 0.14f, z = 0.42f), position = Position(x = 0f, y = -1.08f, z = 1.92f), materialInstance = blue)
        CubeNode(size = Size(x = 2.15f, y = 0.12f, z = 0.42f), position = Position(x = 0f, y = -1.13f, z = 2.32f), materialInstance = blue)
        CubeNode(size = Size(x = 2.35f, y = 0.10f, z = 0.32f), position = Position(x = 0f, y = -1.17f, z = 2.66f), materialInstance = blue)

        // Illuminated walkway edges
        CubeNode(size = Size(x = 0.045f, y = 0.035f, z = 1.45f), position = Position(x = -1.28f, y = -1.14f, z = 2.00f), materialInstance = cyanMat)
        CubeNode(size = Size(x = 0.045f, y = 0.035f, z = 1.45f), position = Position(x = 1.28f, y = -1.14f, z = 2.00f), materialInstance = cyanMat)

        // Entrance lighting pillars
        CubeNode(size = Size(x = 0.13f, y = 0.75f, z = 0.13f), position = Position(x = -1.48f, y = -0.78f, z = 2.05f), materialInstance = cyanMat)
        CubeNode(size = Size(x = 0.13f, y = 0.75f, z = 0.13f), position = Position(x = 1.48f, y = -0.78f, z = 2.05f), materialInstance = cyanMat)
    }
}


@Composable
private fun NovatrixInteriorScene(modifier: Modifier = Modifier) {
    SceneView(
        modifier = modifier,
        autoFitContent = true
    ) {
        val floor = remember(materialLoader) {
            materialLoader.createColorInstance(Color(0xFF10243A), metallic = 0f, roughness = 0.8f)
        }
        val wall = remember(materialLoader) {
            materialLoader.createColorInstance(Color(0xFF1A3B55), metallic = 0.15f, roughness = 0.55f)
        }
        val desk = remember(materialLoader) {
            materialLoader.createColorInstance(Color(0xFF263D52), metallic = 0.25f, roughness = 0.45f)
        }
        val cyanMat = remember(materialLoader) {
            materialLoader.createColorInstance(Color(0xFF20CBE0), metallic = 0.2f, roughness = 0.3f)
        }

        val uniformMat = remember(materialLoader) {
            materialLoader.createColorInstance(Color(0xFF087FA8), metallic = 0.15f, roughness = 0.5f)
        }
        val skinMat = remember(materialLoader) {
            materialLoader.createColorInstance(Color(0xFFD9A47D), metallic = 0f, roughness = 0.8f)
        }

        // أرضية المقر
        CubeNode(
            size = Size(8f, 0.16f, 7f),
            position = Position(0f, -1.1f, 0f),
            materialInstance = floor
        )

        // الجدار الخلفي والجدران الجانبية
        CubeNode(Size(8f, 2.4f, 0.16f), Position(0f, 0.1f, -3.4f), materialInstance = wall)
        CubeNode(Size(0.16f, 2.4f, 7f), Position(-3.9f, 0.1f, 0f), materialInstance = wall)
        CubeNode(Size(0.16f, 2.4f, 7f), Position(3.9f, 0.1f, 0f), materialInstance = wall)

        // فواصل داخلية بين مناطق العمل
        CubeNode(Size(0.10f, 1.1f, 2.4f), Position(-1.3f, -0.55f, -1.8f), materialInstance = cyanMat)
        CubeNode(Size(0.10f, 1.1f, 2.4f), Position(1.3f, -0.55f, -1.8f), materialInstance = cyanMat)
        CubeNode(Size(2.5f, 1.1f, 0.10f), Position(-2.55f, -0.55f, 0.2f), materialInstance = wall)
        CubeNode(Size(2.5f, 1.1f, 0.10f), Position(2.55f, -0.55f, 0.2f), materialInstance = wall)

        // مكتب الاستقبال الأمامي
        CubeNode(Size(2.0f, 0.35f, 0.65f), Position(0f, -0.72f, 2.35f), materialInstance = desk)
        CubeNode(Size(1.5f, 0.06f, 0.08f), Position(0f, -0.50f, 2.35f), materialInstance = cyanMat)

        // ستة مكاتب للأقسام
        CubeNode(Size(1.15f, 0.18f, 0.65f), Position(-2.35f, -0.65f, -2.25f), materialInstance = desk)
        CubeNode(Size(1.15f, 0.18f, 0.65f), Position(0f, -0.65f, -2.25f), materialInstance = desk)
        CubeNode(Size(1.15f, 0.18f, 0.65f), Position(2.35f, -0.65f, -2.25f), materialInstance = desk)
        CubeNode(Size(1.15f, 0.18f, 0.65f), Position(-2.35f, -0.65f, 0.45f), materialInstance = desk)
        CubeNode(Size(1.15f, 0.18f, 0.65f), Position(0f, -0.65f, 0.45f), materialInstance = desk)
        CubeNode(Size(1.15f, 0.18f, 0.65f), Position(2.35f, -0.65f, 0.45f), materialInstance = desk)

        // شاشات العمل
        CubeNode(Size(0.48f, 0.38f, 0.06f), Position(-2.35f, -0.35f, -2.48f), materialInstance = cyanMat)
        CubeNode(Size(0.48f, 0.38f, 0.06f), Position(0f, -0.35f, -2.48f), materialInstance = cyanMat)
        CubeNode(Size(0.48f, 0.38f, 0.06f), Position(2.35f, -0.35f, -2.48f), materialInstance = cyanMat)
        CubeNode(Size(0.48f, 0.38f, 0.06f), Position(-2.35f, -0.35f, 0.22f), materialInstance = cyanMat)
        CubeNode(Size(0.48f, 0.38f, 0.06f), Position(0f, -0.35f, 0.22f), materialInstance = cyanMat)
        CubeNode(Size(0.48f, 0.38f, 0.06f), Position(2.35f, -0.35f, 0.22f), materialInstance = cyanMat)

        // 18 موظفاً: مجسمات أولية بأجسام ورؤوس
        val employeePositions = listOf(
            Triple(-2.8f, -1.15f, -1.25f),
            Triple(-2.35f, -1.15f, -1.25f),
            Triple(-1.9f, -1.15f, -1.25f),
            Triple(-0.45f, -1.15f, -1.25f),
            Triple(0f, -1.15f, -1.25f),
            Triple(0.45f, -1.15f, -1.25f),
            Triple(1.9f, -1.15f, -1.25f),
            Triple(2.35f, -1.15f, -1.25f),
            Triple(2.8f, -1.15f, -1.25f),
            Triple(-2.8f, -1.15f, 1.35f),
            Triple(-2.35f, -1.15f, 1.35f),
            Triple(-1.9f, -1.15f, 1.35f),
            Triple(-0.45f, -1.15f, 1.35f),
            Triple(0f, -1.15f, 1.35f),
            Triple(0.45f, -1.15f, 1.35f),
            Triple(1.9f, -1.15f, 1.35f),
            Triple(2.35f, -1.15f, 1.35f),
            Triple(2.8f, -1.15f, 1.35f)
        )

        employeePositions.forEach { (x, y, z) ->
            CubeNode(
                size = Size(0.24f, 0.42f, 0.20f),
                position = Position(x, y + 0.28f, z),
                materialInstance = uniformMat
            )
            CubeNode(
                size = Size(0.20f, 0.20f, 0.20f),
                position = Position(x, y + 0.59f, z),
                materialInstance = skinMat
            )
        }
    }
}

@Composable
private fun HQHotspot(
    number: String,
    label: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        color = Color(0xF20B2034),
        contentColor = Color.White,
        shape = RoundedCornerShape(17.dp),
        border = androidx.compose.foundation.BorderStroke(1.2.dp, cyan),
        shadowElevation = 12.dp,
        modifier = modifier.width(154.dp).clickable { onClick() }
    ) {
        Column(
            Modifier.padding(horizontal = 13.dp, vertical = 11.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(number, color = cyan, fontSize = 11.sp,
                    fontWeight = FontWeight.Black)
                Spacer(Modifier.width(8.dp))
                Text("NOVATRIX • DIVISION",
                    color = Color(0xFF9AB8C8), fontSize = 7.sp)
            }
            Spacer(Modifier.height(5.dp))
            Text(label, fontSize = 13.sp, fontWeight = FontWeight.ExtraBold)
            Text(subtitle, color = Color(0xFF8DDDE8), fontSize = 9.sp)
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
