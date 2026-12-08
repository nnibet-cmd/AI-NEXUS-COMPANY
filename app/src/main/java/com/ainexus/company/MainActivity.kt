package com.ainexus.company

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalLayoutDirection

private data class Agent(val name: String, val role: String, val department: String)

private val agents = listOf(
    Agent("CEO Agent", "المدير التنفيذي", "القيادة والإدارة"),
    Agent("Strategy Agent", "التخطيط والاستراتيجية", "القيادة والإدارة"),
    Agent("Operations Agent", "إدارة العمليات", "القيادة والإدارة"),
    Agent("Research Agent", "البحث", "البحث والتحليل"),
    Agent("Data Analyst Agent", "تحليل البيانات", "البحث والتحليل"),
    Agent("Intelligence Agent", "جمع المعلومات والتحقق", "البحث والتحليل"),
    Agent("Programmer Agent", "البرمجة", "البرمجة والتكنولوجيا"),
    Agent("Architect Agent", "هندسة الأنظمة", "البرمجة والتكنولوجيا"),
    Agent("QA Agent", "اختبار ومراقبة الجودة", "البرمجة والتكنولوجيا"),
    Agent("Marketing Agent", "التسويق", "التسويق والمبيعات"),
    Agent("Ads Agent", "الإعلانات", "التسويق والمبيعات"),
    Agent("Sales Agent", "المبيعات", "التسويق والمبيعات"),
    Agent("Writer Agent", "الكتابة", "الإبداع والمحتوى"),
    Agent("Designer Agent", "التصميم", "الإبداع والمحتوى"),
    Agent("Video Agent", "إنتاج الفيديو", "الإبداع والمحتوى"),
    Agent("Finance Agent", "المالية", "المالية وخدمة العملاء"),
    Agent("Customer Support Agent", "خدمة العملاء", "المالية وخدمة العملاء"),
    Agent("Business Development Agent", "تطوير الأعمال", "المالية وخدمة العملاء")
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
    var selected by remember { mutableStateOf("الكل") }
    val departments = listOf("الكل", "القيادة والإدارة", "البحث والتحليل", "البرمجة والتكنولوجيا",
        "التسويق والمبيعات", "الإبداع والمحتوى", "المالية وخدمة العملاء")

    MaterialTheme(colorScheme = darkColorScheme(
        background = navy, surface = panel, primary = cyan,
        onBackground = Color.White, onSurface = Color.White
    )) {
        CompositionLocalProvider(LocalLayoutDirection provides androidx.compose.ui.unit.LayoutDirection.Rtl) {
            Scaffold(containerColor = navy) { padding ->
                LazyColumn(
                    modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        Spacer(Modifier.height(18.dp))
                        Row(verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()) {
                            Column {
                                Text("AI NEXUS", color = cyan, fontSize = 27.sp, fontWeight = FontWeight.Black)
                                Text("COMPANY • AI BUSINESS ECOSYSTEM", color = Color.LightGray, fontSize = 10.sp)
                            }
                            LanguagePicker(language) { language = it }
                        }
                    }
                    item {
                        Card(colors = CardDefaults.cardColors(containerColor = panel),
                            shape = RoundedCornerShape(20.dp)) {
                            Column(Modifier.fillMaxWidth().padding(18.dp)) {
                                Text("مرحباً بك، المدير", fontSize = 21.sp, fontWeight = FontWeight.Bold)
                                Spacer(Modifier.height(6.dp))
                                Text("مركز قيادة شركتك الذكية", color = Color.LightGray)
                                Spacer(Modifier.height(16.dp))
                                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                    StatCard("18", "وكيل ذكي", Modifier.weight(1f))
                                    StatCard("06", "إدارات", Modifier.weight(1f))
                                    StatCard("03", "لغات", Modifier.weight(1f))
                                }
                            }
                        }
                    }
                    item {
                        Text("إدارات الشركة", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Row(horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                            departments.take(3).forEach { dep ->
                                FilterChip(selected == dep, { selected = dep }, label = {
                                    Text(if (dep == "الكل") "الكل" else dep.substringBefore(" "))
                                })
                            }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                            departments.drop(3).forEach { dep ->
                                FilterChip(selected == dep, { selected = dep }, label = {
                                    Text(dep.substringBefore(" "))
                                })
                            }
                        }
                    }
                    val visibleAgents = agents.filter { selected == "الكل" || it.department == selected }
                    item { Text("فريق الوكلاء (${visibleAgents.size})", fontSize = 18.sp, fontWeight = FontWeight.Bold) }
                    items(visibleAgents) { agent ->
                        Card(colors = CardDefaults.cardColors(containerColor = panel),
                            shape = RoundedCornerShape(14.dp)) {
                            Row(Modifier.fillMaxWidth().padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically) {
                                Box(Modifier.size(42.dp).background(Color(0xFF17394B), RoundedCornerShape(12.dp)),
                                    contentAlignment = Alignment.Center) {
                                    Text("AI", color = cyan, fontWeight = FontWeight.Bold)
                                }
                                Spacer(Modifier.width(12.dp))
                                Column(Modifier.weight(1f)) {
                                    Text(agent.role, fontWeight = FontWeight.Bold)
                                    Text(agent.name, color = Color.LightGray, fontSize = 12.sp)
                                    Text(agent.department, color = cyan, fontSize = 10.sp)
                                }
                                Text("جاهز", color = Color(0xFF6CE0A0), fontSize = 11.sp)
                            }
                        }
                    }
                    item {
                        Text(
                            "نسخة تأسيسية: ربط الوكلاء بالنماذج وتنفيذ المهام سيضاف في المراحل التالية.",
                            color = Color.LightGray, fontSize = 11.sp, textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth().padding(vertical = 18.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StatCard(value: String, label: String, modifier: Modifier = Modifier) {
    Card(modifier, colors = CardDefaults.cardColors(containerColor = Color(0xFF1A3046)),
        shape = RoundedCornerShape(12.dp)) {
        Column(Modifier.fillMaxWidth().padding(10.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(value, color = cyan, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text(label, color = Color.LightGray, fontSize = 10.sp)
        }
    }
}

@Composable
private fun LanguagePicker(current: String, onChange: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    Box {
        TextButton(onClick = { expanded = true }) { Text(current, color = cyan) }
        DropdownMenu(expanded, { expanded = false }) {
            listOf("العربية", "English", "Français").forEach {
                DropdownMenuItem(text = { Text(it) }, onClick = {
                    onChange(it); expanded = false
                })
            }
        }
    }
}
