package com.ainexus.company

import io.github.sceneview.SceneView
import io.github.sceneview.math.Position
import io.github.sceneview.math.Size

import android.os.Bundle
import java.io.IOException
import java.net.URL
import java.net.HttpURLConnection
import org.json.JSONObject
import kotlinx.coroutines.withContext
import kotlinx.coroutines.launch
import kotlinx.coroutines.Dispatchers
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

                if (!insideHQ) {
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
            } else {
                Column(
                    Modifier
                        .align(Alignment.CenterStart)
                        .padding(start = 12.dp)
                        .width(190.dp),
                    verticalArrangement = Arrangement.spacedBy(7.dp)
                ) {
                    Text(
                        if (english) "INSIDE NOVATRIX" else "أقسام الشركة",
                        color = cyan,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Black
                    )
                    departments.forEachIndexed { index, department ->
                        Surface(
                            color = Color(0xE60B2034),
                            contentColor = Color.White,
                            shape = RoundedCornerShape(12.dp),
                            border = androidx.compose.foundation.BorderStroke(1.dp, cyan),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { selectedDepartment = department }
                        ) {
                            Row(
                                Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    "0${index + 1}",
                                    color = cyan,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Black
                                )
                                Spacer(Modifier.width(9.dp))
                                Text(
                                    department,
                                    color = Color.White,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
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


private fun getAgentId(name: String): String = when (name) {
    "CEO Agent" -> "ceo"
    "Strategy Agent" -> "strategy"
    "Operations Agent" -> "operations"
    "Research Agent" -> "research"
    "Data Analyst Agent" -> "data_analyst"
    "Intelligence Agent" -> "intelligence"
    "Programmer Agent" -> "programmer"
    "Architect Agent" -> "architect"
    "QA Agent" -> "qa"
    "Marketing Agent" -> "marketing"
    "Ads Agent" -> "ads"
    "Sales Agent" -> "sales"
    "Writer Agent" -> "writer"
    "Designer Agent" -> "designer"
    "Video Agent" -> "video"
    "Finance Agent" -> "finance"
    "Customer Support Agent" -> "customer_support"
    "Business Development Agent" -> "business_development"
    else -> "ceo"
}

private suspend fun askNovatrixGemini(
    agentId: String,
    message: String
): String = withContext(Dispatchers.IO) {
    val connection = (URL("http://127.0.0.1:3000/api/chat")
        .openConnection() as HttpURLConnection)

    try {
        connection.requestMethod = "POST"
        connection.connectTimeout = 15000
        connection.readTimeout = 90000
        connection.doOutput = true
        connection.setRequestProperty(
            "Content-Type",
            "application/json; charset=utf-8"
        )

        val payload = JSONObject()
            .put("agentId", agentId)
            .put("provider", "gemini")
            .put("message", message)
            .toString()

        connection.outputStream.use {
            it.write(payload.toByteArray(Charsets.UTF_8))
        }

        val status = connection.responseCode
        val stream = if (status in 200..299) {
            connection.inputStream
        } else {
            connection.errorStream
        }

        val response = stream?.bufferedReader()?.use { it.readText() }.orEmpty()

        if (status !in 200..299) {
            val error = try {
                JSONObject(response).optString("error", response)
            } catch (_: Exception) {
                response
            }
            throw IOException("Server error $status: $error")
        }

        val answer = JSONObject(response).optString("answer")
        if (answer.isBlank()) {
            throw IOException("Gemini returned an empty answer")
        }
        answer
    } finally {
        connection.disconnect()
    }
}

@Composable
private fun BoxScope.AgentWorkspace(
    agent: Agent,
    english: Boolean,
    onBack: () -> Unit
) {
    var taskInput by remember(agent.name) { mutableStateOf("") }
    var answer by remember(agent.name) { mutableStateOf("") }
    var error by remember(agent.name) { mutableStateOf("") }
    var loading by remember(agent.name) { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    Surface(
        color = panel,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        modifier = Modifier.align(Alignment.BottomCenter)
            .fillMaxWidth()
            .heightIn(min = 400.dp, max = 650.dp)
    ) {
        Column(
            Modifier.padding(18.dp)
        ) {
            TextButton(onClick = onBack) {
                Text(
                    if (english) "← BACK TO DEPARTMENT"
                    else "→ الرجوع للقسم",
                    color = cyan
                )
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

            Spacer(Modifier.height(14.dp))

            Text(
                if (english) "GEMINI AI WORKSPACE"
                else "مساحة العمل بالذكاء الاصطناعي",
                color = cyan,
                fontWeight = FontWeight.Bold
            )

            OutlinedTextField(
                value = taskInput,
                onValueChange = { taskInput = it },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text(
                        if (english) "Write your request"
                        else "اكتب طلبك للموظف"
                    )
                },
                enabled = !loading
            )

            Spacer(Modifier.height(8.dp))

            Button(
                onClick = {
                    val message = taskInput.trim()
                    if (message.isNotEmpty() && !loading) {
                        loading = true
                        error = ""
                        answer = ""
                        taskInput = message

                        scope.launch {
                            try {
                                answer = askNovatrixGemini(
                                    getAgentId(agent.name),
                                    message
                                )
                            } catch (e: Exception) {
                                error = e.message ?: "Connection failed"
                            } finally {
                                loading = false
                            }
                        }
                    }
                },
                enabled = taskInput.isNotBlank() && !loading,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    when {
                        loading -> if (english) "CONNECTING TO GEMINI..."
                                    else "جاري الاتصال بـ Gemini..."
                        english -> "SEND TO GEMINI"
                        else -> "إرسال إلى Gemini"
                    }
                )
            }

            if (loading) {
                LinearProgressIndicator(
                    modifier = Modifier.fillMaxWidth(),
                    color = cyan
                )
            }

            if (error.isNotBlank()) {
                Text(
                    error,
                    color = Color(0xFFFF7777),
                    modifier = Modifier.padding(top = 10.dp)
                )
            }

            if (answer.isNotBlank()) {
                Spacer(Modifier.height(12.dp))
                Text(
                    if (english) "AI RESPONSE" else "جواب الموظف الذكي",
                    color = cyan,
                    fontWeight = FontWeight.Bold
                )
                Surface(
                    color = Color(0xFF1A344B),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        answer,
                        color = Color.White,
                        modifier = Modifier.padding(14.dp)
                    )
                }
            }
        }
    }
}
