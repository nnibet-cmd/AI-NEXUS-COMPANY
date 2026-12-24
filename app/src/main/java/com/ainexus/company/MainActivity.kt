package com.ainexus.company

import androidx.compose.foundation.verticalScroll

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
import androidx.compose.foundation.border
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
    var activeTab by remember { mutableStateOf("home") }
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
            Box(Modifier.fillMaxSize().background(navy))

            Box(
                Modifier.fillMaxSize().background(Color(0x3305101D))
            )


if (selectedAgent == null && selectedDepartment == null && !showCEO) {
    when (activeTab) {
        "home" -> NovatrixHomeScreen(
            english = english,
            onLanguage = { english = !english },
            onCEO = { showCEO = true },
            onDepartment = { selectedDepartment = it },
            onHome = { activeTab = "home" },
            onTeam = { activeTab = "team" },
            onTasks = { activeTab = "tasks" },
            onMonitoring = { activeTab = "monitor" }
        )
        "team" -> NovatrixTeamScreen(
            english = english,
            onAgent = { selectedAgent = it },
            onNavigate = { activeTab = it }
        )
        "tasks" -> NovatrixTasksScreen(
            english = english,
            onNavigate = { activeTab = it }
        )
        "monitor" -> NovatrixMonitorScreen(
            english = english,
            onNavigate = { activeTab = it }
        )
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

                var liveTasks by remember { mutableStateOf<List<NovatrixTask>>(emptyList()) }
                var tasksLoading by remember { mutableStateOf(false) }
                var tasksError by remember { mutableStateOf("") }
                var providerStatus by remember { mutableStateOf<List<NovatrixProvider>>(emptyList()) }
                var providerError by remember { mutableStateOf("") }
                var auditEntries by remember { mutableStateOf<List<NovatrixAuditEntry>>(emptyList()) }
                var auditError by remember { mutableStateOf("") }
                var monitoringData by remember { mutableStateOf<JSONObject?>(null) }
                var monitoringLoading by remember { mutableStateOf(false) }
                var monitoringError by remember { mutableStateOf("") }
                var selectedWorkspaceAgent by remember { mutableStateOf("ceo") }
                var workspaceTasks by remember { mutableStateOf<List<NovatrixTask>>(emptyList()) }
                var workspaceLoading by remember { mutableStateOf(false) }
                var workspaceError by remember { mutableStateOf("") }
                var orchestrationInput by remember { mutableStateOf("") }
                var orchestrationLoading by remember { mutableStateOf(false) }
                var orchestrationMessage by remember { mutableStateOf("") }
                var orchestrationError by remember { mutableStateOf("") }
                var orchestrationTasks by remember { mutableStateOf<List<NovatrixTask>>(emptyList()) }
                var ownerApprovalToken by remember { mutableStateOf("") }
                var approvalActionMessage by remember { mutableStateOf("") }
                var approvalActionTaskId by remember { mutableStateOf("") }

                val ceoScope = rememberCoroutineScope()

                LaunchedEffect(Unit) {
                    tasksLoading = true
                    try {
                        liveTasks = loadNovatrixTasks()
                        tasksError = ""
                        providerStatus = loadNovatrixProviders()
                        providerError = ""
                        auditEntries = loadNovatrixAudit()
                        auditError = ""
                    } catch (e: Exception) {
                        tasksError = e.message ?: "Connection failed"
                        providerError = e.message ?: "Provider connection failed"
                    } finally {
                        tasksLoading = false
                    }

                    monitoringLoading = true
                    try {
                        monitoringData = loadNovatrixMonitoring()
                        monitoringError = ""
                    } catch (e: Exception) {
                        monitoringError = e.message ?: "Monitoring connection failed"
                    } finally {
                        monitoringLoading = false
                    }
                }

                LaunchedEffect(selectedWorkspaceAgent) {
                    workspaceLoading = true
                    workspaceError = ""
                    try {
                        workspaceTasks = loadNovatrixAgentWorkspace(selectedWorkspaceAgent)
                    } catch (e: Exception) {
                        workspaceTasks = emptyList()
                        workspaceError = e.message ?: "Workspace connection failed"
                    } finally {
                        workspaceLoading = false
                    }
                }


                Surface(
                    color = Color(0xF2071321),
                    modifier = Modifier.fillMaxSize()
                ) {
                    Column(
                        Modifier.fillMaxSize()
                            .verticalScroll(androidx.compose.foundation.rememberScrollState())
                            .padding(18.dp)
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
                            TextButton(onClick = {
                                showCEO = false
                                activeTab = "home"
                            }) {
                                Text(if (english) "CLOSE" else "إغلاق", color = cyan)
                            }
                        }

                        Surface(
                            color = Color(0xFF102B40),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(Modifier.padding(13.dp)) {
                                Text(
                                    if (english) "CEO MULTI-AGENT COMMAND"
                                    else "مركز أوامر المدير التنفيذي",
                                    color = cyan,
                                    fontWeight = FontWeight.Black,
                                    fontSize = 14.sp
                                )
                                Text(
                                    if (english) "Describe a goal. CEO selects and delegates it to the best agents."
                                    else "اكتب الهدف، والمدير التنفيذي يختار الوكلاء المناسبين ويوزع عليهم المهام.",
                                    color = Color.LightGray,
                                    fontSize = 10.sp
                                )
                                Spacer(Modifier.height(8.dp))
                                OutlinedTextField(
                                    value = orchestrationInput,
                                    onValueChange = { orchestrationInput = it },
                                    modifier = Modifier.fillMaxWidth(),
                                    enabled = !orchestrationLoading,
                                    minLines = 2,
                                    maxLines = 4,
                                    label = {
                                        Text(if (english) "Company task / goal" else "المهمة أو الهدف ديال الشركة")
                                    }
                                )
                                Spacer(Modifier.height(8.dp))
                                Button(
                                    onClick = {
                                        val request = orchestrationInput.trim()
                                        if (request.isNotEmpty() && !orchestrationLoading) {
                                            orchestrationLoading = true
                                            orchestrationError = ""
                                            orchestrationMessage = ""
                                            orchestrationTasks = emptyList()
                                            ceoScope.launch {
                                                try {
                                                    val response = submitNovatrixOrchestration(request)
                                                    val approvalRequired = response.optBoolean("approvalRequired", false)
                                                    if (approvalRequired) {
                                                        orchestrationMessage =
                                                            if (english) "Waiting for your approval before CEO can delegate."
                                                            else "المهمة كتسنى موافقتك قبل ما المدير يوزعها."
                                                    } else {
                                                        val array = response.optJSONArray("delegatedTasks")
                                                        val parsedTasks = mutableListOf<NovatrixTask>()
                                                        if (array != null) {
                                                            for (i in 0 until array.length()) {
                                                                val item = array.optJSONObject(i) ?: continue
                                                                parsedTasks.add(
                                                                    NovatrixTask(
                                                                        id = item.optString("id"),
                                                                        agentId = item.optString("agentId"),
                                                                        message = item.optString("message"),
                                                                        status = item.optString("status", "UNKNOWN"),
                                                                        result = item.optString("result").takeIf { it.isNotBlank() },
                                                                        error = item.optString("error").takeIf { it.isNotBlank() },
                                                                        approvalRequired = item.optBoolean("approvalRequired", false),
                    parentTaskId = item.optString("parentTaskId").takeIf { it.isNotBlank() && it != "null" }
                                                                    )
                                                                )
                                                            }
                                                        }
                                                        orchestrationTasks = parsedTasks
                                                        liveTasks = loadNovatrixTasks()
                                                        auditEntries = loadNovatrixAudit()
                                                        workspaceTasks = loadNovatrixAgentWorkspace(selectedWorkspaceAgent)
                                                        orchestrationMessage =
                                                            if (english) "CEO delegated ${parsedTasks.size} task(s). Results are shown below."
                                                            else "المدير وزع ${parsedTasks.size} مهمة. النتائج باينة لتحت."
                                                    }
                                                } catch (e: Exception) {
                                                    orchestrationError = e.message ?: "CEO orchestration failed"
                                                } finally {
                                                    orchestrationLoading = false
                                                }
                                            }
                                        }
                                    },
                                    enabled = orchestrationInput.isNotBlank() && !orchestrationLoading,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        when {
                                            orchestrationLoading -> if (english) "CEO IS DELEGATING..." else "المدير كيوزع المهام..."
                                            english -> "EXECUTE CEO DELEGATION"
                                            else -> "نفّذ ووزّع المهمة"
                                        }
                                    )
                                }
                                if (orchestrationLoading) {
                                    LinearProgressIndicator(
                                        modifier = Modifier.fillMaxWidth(),
                                        color = cyan
                                    )
                                }
                                if (orchestrationMessage.isNotBlank()) {
                                    Text(orchestrationMessage, color = Color(0xFF62D99A), fontSize = 10.sp)
                                }
                                if (orchestrationError.isNotBlank()) {
                                    Text(orchestrationError, color = Color(0xFFFF8888), fontSize = 10.sp)
                                }
                                orchestrationTasks.forEach { task ->
                                    Surface(
                                        color = Color(0xFF1A344B),
                                        shape = RoundedCornerShape(10.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Column(Modifier.padding(9.dp)) {
                                            Text(
                                                "${task.agentId.uppercase()} • ${task.status}",
                                                color = cyan,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 10.sp
                                            )
                                            Text(task.message, color = Color.White, fontSize = 10.sp)
                                            task.result?.let {
                                                Text(it.take(500), color = Color(0xFFB9DCCB), fontSize = 9.sp)
                                            }
                                            task.error?.let {
                                                Text(it, color = Color(0xFFFF8888), fontSize = 9.sp)
                                            }
                                            if (task.approvalRequired) {
                                                Text(
                                                    if (english) "OWNER APPROVAL REQUIRED"
                                                    else "تتطلب موافقة المالك",
                                                    color = Color(0xFFFFC857),
                                                    fontSize = 9.sp
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        Spacer(Modifier.height(18.dp))

                        Row(
                            Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                if (english) "LIVE OPERATIONS" else "مراقبة العمليات",
                                color = cyan,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                            Button(
                                enabled = !tasksLoading,
                                onClick = {
                                    ceoScope.launch {
                                        tasksLoading = true
                                        try {
                                            liveTasks = loadNovatrixTasks()
                                            tasksError = ""
                                            providerStatus = loadNovatrixProviders()
                                            providerError = ""
                                            auditEntries = loadNovatrixAudit()
                                            auditError = ""
                                        } catch (e: Exception) {
                                            tasksError = e.message ?: "Connection failed"
                                        } finally {
                                            tasksLoading = false
                                        }
                                    }
                                }
                            ) {
                                Text(if (tasksLoading) "..." else if (english) "REFRESH" else "تحديث")
                            }
                        }

                        if (tasksError.isNotBlank()) {
                            Text(
                                tasksError,
                                color = Color(0xFFFF8888),
                                fontSize = 10.sp
                            )
                        }

                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            val stats = listOf(
                                Triple(liveTasks.count { it.status == "PENDING_APPROVAL" }, if (english) "PENDING" else "موافقة", Color(0xFFFFC857)),
                                Triple(liveTasks.count { it.status == "COMPLETED" }, if (english) "DONE" else "مكتملة", Color(0xFF62D99A)),
                                Triple(liveTasks.count { it.status == "RUNNING" }, if (english) "RUNNING" else "جارية", cyan),
                                Triple(liveTasks.count { it.status == "FAILED" }, if (english) "FAILED" else "فاشلة", Color(0xFFFF7777))
                            )
                            stats.forEach { stat ->
                                Surface(
                                    color = panel,
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Column(Modifier.padding(8.dp)) {
                                        Text(
                                            stat.first.toString(),
                                            color = stat.third,
                                            fontSize = 21.sp,
                                            fontWeight = FontWeight.Black
                                        )
                                        Text(stat.second, color = Color.White, fontSize = 9.sp)
                                    }
                                }
                            }
                        }


                        // Secure owner approval center. The token remains transient in UI memory.
                        val pendingApprovalTasks = liveTasks.filter {
                            it.status == "PENDING_APPROVAL"
                        }

                        Surface(
                            color = Color(0xFF302A1B),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    if (english) "OWNER APPROVAL CENTER"
                                    else "مركز موافقات المالك",
                                    color = Color(0xFFFFC857),
                                    fontWeight = FontWeight.Black,
                                    fontSize = 13.sp
                                )
                                Text(
                                    if (english)
                                        "${pendingApprovalTasks.size} task(s) require your approval."
                                    else
                                        "${pendingApprovalTasks.size} مهمة كتسنى موافقتك.",
                                    color = Color.White,
                                    fontSize = 10.sp
                                )

                                if (pendingApprovalTasks.isNotEmpty()) {
                                    OutlinedTextField(
                                        value = ownerApprovalToken,
                                        onValueChange = { ownerApprovalToken = it },
                                        modifier = Modifier.fillMaxWidth(),
                                        singleLine = true,
                                        label = {
                                            Text(if (english) "Owner approval token" else "رمز موافقة المالك")
                                        },
                                        visualTransformation = androidx.compose.ui.text.input.PasswordVisualTransformation()
                                    )
                                    Text(
                                        if (english)
                                            "Entered only for this session; never saved by the app."
                                        else
                                            "الرمز كيبقى مؤقت فالذاكرة وما كيتحفظش فالتطبيق.",
                                        color = Color.LightGray,
                                        fontSize = 9.sp
                                    )
                                }

                                if (approvalActionMessage.isNotBlank()) {
                                    Text(
                                        approvalActionMessage,
                                        color = if (approvalActionMessage.startsWith("ERROR:"))
                                            Color(0xFFFF8888) else Color(0xFF62D99A),
                                        fontSize = 10.sp
                                    )
                                }

                                pendingApprovalTasks.forEach { pendingTask ->
                                    Surface(
                                        color = Color(0xFF182F43),
                                        shape = RoundedCornerShape(10.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Column(
                                            Modifier.padding(9.dp),
                                            verticalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            Text(
                                                "${pendingTask.agentId.uppercase()} • ${pendingTask.id.take(8)}",
                                                color = Color(0xFFFFC857),
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 10.sp
                                            )
                                            Text(
                                                pendingTask.message.take(300),
                                                color = Color.White,
                                                fontSize = 10.sp
                                            )
                                            Row(
                                                Modifier.fillMaxWidth(),
                                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                                            ) {
                                                Button(
                                                    modifier = Modifier.weight(1f),
                                                    enabled = ownerApprovalToken.isNotBlank() &&
                                                        approvalActionTaskId.isBlank(),
                                                    onClick = {
                                                        val token = ownerApprovalToken.trim()
                                                        approvalActionTaskId = pendingTask.id
                                                        approvalActionMessage = ""
                                                        ceoScope.launch {
                                                            try {
                                                                submitNovatrixTaskDecision(
                                                                    pendingTask.id, true, token
                                                                )
                                                                ownerApprovalToken = ""
                                                                liveTasks = loadNovatrixTasks()
                                                                auditEntries = loadNovatrixAudit()
                                                                approvalActionMessage =
                                                                    if (english) "Task approved and processed."
                                                                    else "تمت الموافقة على المهمة ومعالجتها."
                                                            } catch (e: Exception) {
                                                                approvalActionMessage =
                                                                    "ERROR: ${e.message ?: "Approval failed"}"
                                                            } finally {
                                                                approvalActionTaskId = ""
                                                            }
                                                        }
                                                    }
                                                ) {
                                                    Text(
                                                        if (approvalActionTaskId == pendingTask.id)
                                                            "..." else if (english) "APPROVE" else "موافقة"
                                                    )
                                                }

                                                OutlinedButton(
                                                    modifier = Modifier.weight(1f),
                                                    enabled = ownerApprovalToken.isNotBlank() &&
                                                        approvalActionTaskId.isBlank(),
                                                    onClick = {
                                                        val token = ownerApprovalToken.trim()
                                                        approvalActionTaskId = pendingTask.id
                                                        approvalActionMessage = ""
                                                        ceoScope.launch {
                                                            try {
                                                                submitNovatrixTaskDecision(
                                                                    pendingTask.id, false, token
                                                                )
                                                                ownerApprovalToken = ""
                                                                liveTasks = loadNovatrixTasks()
                                                                auditEntries = loadNovatrixAudit()
                                                                approvalActionMessage =
                                                                    if (english) "Task rejected."
                                                                    else "تم رفض المهمة."
                                                            } catch (e: Exception) {
                                                                approvalActionMessage =
                                                                    "ERROR: ${e.message ?: "Rejection failed"}"
                                                            } finally {
                                                                approvalActionTaskId = ""
                                                            }
                                                        }
                                                    }
                                                ) {
                                                    Text(if (english) "REJECT" else "رفض")
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        Spacer(Modifier.height(12.dp))

                        // Live backend monitoring dashboard.
                        Surface(
                            color = Color(0xFF102B40),
                            shape = RoundedCornerShape(13.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                Modifier.padding(11.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(
                                    Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        if (english) "LIVE ENGINE MONITORING"
                                        else "مراقبة محرك NOVATRIX المباشرة",
                                        color = cyan,
                                        fontWeight = FontWeight.Black,
                                        fontSize = 12.sp
                                    )

                                    TextButton(
                                        onClick = {
                                            ceoScope.launch {
                                                monitoringLoading = true
                                                monitoringError = ""
                                                try {
                                                    monitoringData = loadNovatrixMonitoring()
                                                } catch (e: Exception) {
                                                    monitoringError =
                                                        e.message ?: "Monitoring refresh failed"
                                                } finally {
                                                    monitoringLoading = false
                                                }
                                            }
                                        },
                                        enabled = !monitoringLoading
                                    ) {
                                        Text(
                                            if (monitoringLoading) {
                                                if (english) "LOADING..." else "جاري التحديث..."
                                            } else {
                                                if (english) "REFRESH" else "تحديث"
                                            },
                                            color = cyan,
                                            fontSize = 9.sp
                                        )
                                    }
                                }

                                val dashboard =
                                    monitoringData?.optJSONObject("dashboard")

                                if (dashboard != null) {
                                    val statuses =
                                        dashboard.optJSONObject("statuses") ?: JSONObject()

                                    val metrics = listOf(
                                        Triple(
                                            dashboard.optInt("totalTasks", 0).toString(),
                                            if (english) "TOTAL" else "المجموع",
                                            cyan
                                        ),
                                        Triple(
                                            "${dashboard.optInt("successRate", 0)}%",
                                            if (english) "SUCCESS" else "النجاح",
                                            Color(0xFF62D99A)
                                        ),
                                        Triple(
                                            dashboard.optInt("activeTasks", 0).toString(),
                                            if (english) "ACTIVE" else "جارية",
                                            cyan
                                        ),
                                        Triple(
                                            dashboard.optInt("pendingApproval", 0).toString(),
                                            if (english) "APPROVAL" else "موافقة",
                                            Color(0xFFFFC857)
                                        ),
                                        Triple(
                                            statuses.optInt("FAILED", 0).toString(),
                                            if (english) "FAILED" else "فاشلة",
                                            Color(0xFFFF7777)
                                        )
                                    )

                                    Row(
                                        Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                                    ) {
                                        metrics.forEach { metric ->
                                            Surface(
                                                color = Color(0xFF071321),
                                                shape = RoundedCornerShape(8.dp),
                                                modifier = Modifier.weight(1f)
                                            ) {
                                                Column(
                                                    Modifier.padding(
                                                        horizontal = 5.dp,
                                                        vertical = 8.dp
                                                    ),
                                                    horizontalAlignment =
                                                        Alignment.CenterHorizontally
                                                ) {
                                                    Text(
                                                        metric.first,
                                                        color = metric.third,
                                                        fontSize = 15.sp,
                                                        fontWeight = FontWeight.Black
                                                    )
                                                    Text(
                                                        metric.second,
                                                        color = Color.LightGray,
                                                        fontSize = 8.sp
                                                    )
                                                }
                                            }
                                        }
                                    }

                                    Text(
                                        "${if (english) "Queued" else "في الانتظار"}: " +
                                            "${statuses.optInt("QUEUED", 0)}   •   " +
                                        "${if (english) "Running" else "قيد التنفيذ"}: " +
                                            "${statuses.optInt("RUNNING", 0)}   •   " +
                                        "${if (english) "Completed" else "مكتملة"}: " +
                                            "${statuses.optInt("COMPLETED", 0)}   •   " +
                                        "${if (english) "Rejected" else "مرفوضة"}: " +
                                            "${statuses.optInt("REJECTED", 0)}",
                                        color = Color.LightGray,
                                        fontSize = 9.sp
                                    )

                                    Text(
                                        if (english) {
                                            "Backend data • ${dashboard.optInt("terminalTasks", 0)} terminal tasks"
                                        } else {
                                            "بيانات المحرك • ${dashboard.optInt("terminalTasks", 0)} مهمة منتهية"
                                        },
                                        color = Color(0xFF9CB7C9),
                                        fontSize = 8.sp
                                    )
                                } else {
                                    Text(
                                        if (monitoringError.isNotBlank()) {
                                            "${if (english) "Monitoring unavailable" else "المراقبة غير متاحة"}: $monitoringError"
                                        } else {
                                            if (english) "Waiting for monitoring data..."
                                            else "في انتظار بيانات المراقبة..."
                                        },
                                        color = if (monitoringError.isNotBlank()) {
                                            Color(0xFFFF8888)
                                        } else {
                                            Color.LightGray
                                        },
                                        fontSize = 9.sp
                                    )
                                }
                            }
                        }

                        Spacer(Modifier.height(8.dp))

                                    // CEO final decision and report.
                                    val orchestrationArray =
                                        monitoringData?.optJSONArray("orchestrations")
                                    val latestOrchestration =
                                        if (orchestrationArray != null &&
                                            orchestrationArray.length() > 0
                                        ) {
                                            orchestrationArray.optJSONObject(
                                                orchestrationArray.length() - 1
                                            )
                                        } else null

                                    if (latestOrchestration != null) {
                                        val decision = latestOrchestration.optString(
                                            "ceoDecision", ""
                                        )
                                        val decisionLabel = when (decision) {
                                            "SUCCESS" ->
                                                if (english) "FULL SUCCESS" else "نجاح كامل"
                                            "PARTIAL_FAILURE" ->
                                                if (english) "PARTIAL SUCCESS" else "نجاح جزئي"
                                            "BLOCKED" ->
                                                if (english) "BLOCKED" else "محجوب"
                                            "FAILED" ->
                                                if (english) "FAILED" else "فشل"
                                            else ->
                                                if (english) "DECISION PENDING" else "لم يصدر القرار بعد"
                                        }
                                        val reason = latestOrchestration.optString(
                                            "ceoDecisionReason", ""
                                        )
                                        val report = latestOrchestration.optString(
                                            "report", ""
                                        )
                                        val reportError = latestOrchestration.optString(
                                            "reportError", ""
                                        )

                                        Spacer(Modifier.height(7.dp))
                                        Surface(
                                            color = Color(0xFF071321),
                                            shape = RoundedCornerShape(10.dp),
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Column(
                                                Modifier.padding(10.dp),
                                                verticalArrangement =
                                                    Arrangement.spacedBy(6.dp)
                                            ) {
                                                Text(
                                                    if (english) "CEO FINAL DECISION"
                                                    else "القرار النهائي للمدير التنفيذي",
                                                    color = cyan,
                                                    fontWeight = FontWeight.Bold,
                                                    fontSize = 11.sp
                                                )
                                                Text(
                                                    decisionLabel,
                                                    color = when (decision) {
                                                        "SUCCESS" -> Color(0xFF65E6A5)
                                                        "PARTIAL_FAILURE" -> Color(0xFFFFD166)
                                                        "BLOCKED", "FAILED" ->
                                                            Color(0xFFFF8888)
                                                        else -> Color.LightGray
                                                    },
                                                    fontWeight = FontWeight.Black,
                                                    fontSize = 14.sp
                                                )
                                                if (reason.isNotBlank()) {
                                                    Text(
                                                        reason,
                                                        color = Color(0xFFD4E3ED),
                                                        fontSize = 9.sp
                                                    )
                                                }
                                                if (report.isNotBlank()) {
                                                    Text(
                                                        if (english) "FINAL CEO REPORT"
                                                        else "التقرير النهائي",
                                                        color = cyan,
                                                        fontWeight = FontWeight.Bold,
                                                        fontSize = 10.sp
                                                    )
                                                    Text(
                                                        report,
                                                        color = Color.White,
                                                        fontSize = 9.sp
                                                    )
                                                } else if (reportError.isNotBlank()) {
                                                    Text(
                                                        (if (english)
                                                            "Report generation issue: "
                                                         else "تعذر إنشاء التقرير: ") +
                                                            reportError,
                                                        color = Color(0xFFFF8888),
                                                        fontSize = 9.sp
                                                    )
                                                } else if (decision.isBlank()) {
                                                    Text(
                                                        if (english)
                                                            "The decision appears after all delegated tasks finish."
                                                        else
                                                            "سيظهر القرار بعد انتهاء جميع المهام الموزعة.",
                                                        color = Color.LightGray,
                                                        fontSize = 9.sp
                                                    )
                                                }
                                            }
                                        }
                                    }

                        // Persistent CEO orchestration monitor.
                        val ceoOrchestrationParents = liveTasks
                            .filter { parent ->
                                parent.agentId == "ceo" &&
                                liveTasks.any { it.parentTaskId == parent.id }
                            }
                            .take(8)

                        Text(
                            if (english) "CEO ORCHESTRATION MONITOR"
                            else "مركز مراقبة عمليات المدير التنفيذي",
                            color = cyan,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp
                        )

                        if (ceoOrchestrationParents.isEmpty()) {
                            Text(
                                if (english) "No delegated operations recorded yet."
                                else "لا توجد عمليات توزيع مسجلة حالياً.",
                                color = Color.LightGray,
                                fontSize = 10.sp
                            )
                        }

                        ceoOrchestrationParents.forEach { parent ->
                            val children = liveTasks.filter {
                                it.parentTaskId == parent.id
                            }

                            val completed = children.count { it.status == "COMPLETED" }
                            val waiting = children.count { it.status == "PENDING_APPROVAL" }
                            val running = children.count {
                                it.status == "RUNNING" || it.status == "QUEUED"
                            }
                            val failed = children.count {
                                it.status == "FAILED" || it.status == "REJECTED"
                            }

                            val finalReport = runCatching {
                                JSONObject(parent.result ?: "")
                                    .optString("report")
                                    .takeIf { it.isNotBlank() && it != "null" }
                            }.getOrNull()

                            Surface(
                                color = Color(0xFF102B40),
                                shape = RoundedCornerShape(13.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    Modifier.padding(11.dp),
                                    verticalArrangement = Arrangement.spacedBy(7.dp)
                                ) {
                                    Text(
                                        if (english) "CEO OPERATION • ${parent.status}"
                                        else "عملية المدير التنفيذي • ${parent.status}",
                                        color = when (parent.status) {
                                            "COMPLETED" -> Color(0xFF62D99A)
                                            "FAILED", "REJECTED" -> Color(0xFFFF7777)
                                            "PENDING_APPROVAL" -> Color(0xFFFFC857)
                                            else -> cyan
                                        },
                                        fontWeight = FontWeight.Black,
                                        fontSize = 11.sp
                                    )

                                    Text(
                                        parent.message.take(220),
                                        color = Color.White,
                                        fontSize = 10.sp
                                    )

                                    if (finalReport != null) {
                                        Surface(
                                            color = Color(0xFF0B3A35),
                                            shape = RoundedCornerShape(11.dp),
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Column(
                                                Modifier.padding(11.dp),
                                                verticalArrangement = Arrangement.spacedBy(6.dp)
                                            ) {
                                                Text(
                                                    if (english) "CEO FINAL EXECUTIVE REPORT"
                                                    else "التقرير النهائي للمدير التنفيذي",
                                                    color = Color(0xFF62D99A),
                                                    fontWeight = FontWeight.Black,
                                                    fontSize = 12.sp
                                                )
                                                Text(
                                                    finalReport,
                                                    color = Color.White,
                                                    fontSize = 11.sp
                                                )
                                            }
                                        }
                                    }

                                    Row(
                                        Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                                    ) {
                                        listOf(
                                            Triple(completed, if (english) "DONE" else "نجاح", Color(0xFF62D99A)),
                                            Triple(waiting, if (english) "WAIT" else "انتظار", Color(0xFFFFC857)),
                                            Triple(running, if (english) "ACTIVE" else "جاري", cyan),
                                            Triple(failed, if (english) "FAILED" else "فشل", Color(0xFFFF7777))
                                        ).forEach { stat ->
                                            Surface(
                                                color = Color(0xFF071321),
                                                shape = RoundedCornerShape(7.dp),
                                                modifier = Modifier.weight(1f)
                                            ) {
                                                Column(Modifier.padding(6.dp)) {
                                                    Text(
                                                        stat.first.toString(),
                                                        color = stat.third,
                                                        fontWeight = FontWeight.Black,
                                                        fontSize = 15.sp
                                                    )
                                                    Text(
                                                        stat.second,
                                                        color = Color.LightGray,
                                                        fontSize = 8.sp
                                                    )
                                                }
                                            }
                                        }
                                    }

                                    Text(
                                        if (english) "DELEGATED AGENTS • ${children.size}"
                                        else "الوكلاء المشاركون • ${children.size}",
                                        color = cyan,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 9.sp
                                    )

                                    children.forEach { child ->
                                        Surface(
                                            color = Color(0xFF1A344B),
                                            shape = RoundedCornerShape(8.dp),
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Column(
                                                Modifier.padding(8.dp),
                                                verticalArrangement = Arrangement.spacedBy(3.dp)
                                            ) {
                                                Text(
                                                    "${child.agentId.uppercase()} • ${child.status}",
                                                    color = when (child.status) {
                                                        "COMPLETED" -> Color(0xFF62D99A)
                                                        "FAILED", "REJECTED" -> Color(0xFFFF7777)
                                                        "PENDING_APPROVAL" -> Color(0xFFFFC857)
                                                        else -> cyan
                                                    },
                                                    fontWeight = FontWeight.Bold,
                                                    fontSize = 9.sp
                                                )
                                                Text(
                                                    child.message.take(180),
                                                    color = Color.White,
                                                    fontSize = 9.sp
                                                )
                                                child.result?.takeIf { it.isNotBlank() }?.let {
                                                    Text(
                                                        it.take(350),
                                                        color = Color(0xFFB9DCCB),
                                                        fontSize = 9.sp
                                                    )
                                                }
                                                child.error?.takeIf { it.isNotBlank() }?.let {
                                                    Text(
                                                        it.take(180),
                                                        color = Color(0xFFFF8888),
                                                        fontSize = 9.sp
                                                    )
                                                }
                                                if (child.approvalRequired) {
                                                    Text(
                                                        if (english) "OWNER APPROVAL REQUIRED"
                                                        else "تتطلب موافقة المالك",
                                                        color = Color(0xFFFFC857),
                                                        fontSize = 8.sp
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        Text(
                            if (english) "AI PROVIDERS" else "مزودو الذكاء الاصطناعي",
                            color = cyan,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )

                        if (providerError.isNotBlank()) {
                            Text(
                                providerError,
                                color = Color(0xFFFF8888),
                                fontSize = 10.sp
                            )
                        }

                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            providerStatus.forEach { provider ->
                                Surface(
                                    color = panel,
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Column(Modifier.padding(8.dp)) {
                                        Text(
                                            provider.id.uppercase(),
                                            color = Color.White,
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            if (provider.configured) {
                                                if (english) "KEY CONFIGURED" else "المفتاح مهيأ"
                                            } else {
                                                if (english) "NOT CONFIGURED" else "غير مهيأ"
                                            },
                                            color = if (provider.configured)
                                                Color(0xFF62D99A)
                                            else Color(0xFFFFC857),
                                            fontSize = 9.sp
                                        )
                                        Text(
                                            provider.model,
                                            color = Color.LightGray,
                                            fontSize = 8.sp,
                                            maxLines = 2
                                        )
                                    }
                                }
                            }
                        }

                        // Individual workspace for each of the 18 agents.
                        val workspaceAgents = listOf(
                            "ceo" to "CEO",
                            "strategy" to "Strategy",
                            "operations" to "Operations",
                            "research" to "Research",
                            "data_analyst" to "Data Analyst",
                            "intelligence" to "Intelligence",
                            "programmer" to "Programmer",
                            "architect" to "Architect",
                            "qa" to "QA",
                            "marketing" to "Marketing",
                            "ads" to "Ads",
                            "sales" to "Sales",
                            "writer" to "Writer",
                            "designer" to "Designer",
                            "video" to "Video",
                            "finance" to "Finance",
                            "customer_support" to "Customer Support",
                            "business_development" to "Business Development"
                        )
                        val agentTasks = workspaceTasks

                        Text(
                            if (english) "AGENT WORKSPACES • 18 AI EMPLOYEES"
                            else "مساحات عمل الوكلاء • 18 موظفاً ذكياً",
                            color = cyan,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )

                        Text(
                            if (english) "SELECT AN AGENT"
                            else "اختر الوكيل",
                            color = Color.LightGray,
                            fontSize = 10.sp
                        )

                        Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                            workspaceAgents.chunked(6).forEach { group ->
                                Row(
                                    Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                                ) {
                                    group.forEach { (id, label) ->
                                        val selected = selectedWorkspaceAgent == id
                                        Surface(
                                            color = if (selected) Color(0xFF15516A) else panel,
                                            shape = RoundedCornerShape(8.dp),
                                            modifier = Modifier
                                                .weight(1f)
                                                .clickable { selectedWorkspaceAgent = id }
                                        ) {
                                            Text(
                                                label,
                                                color = if (selected) Color.White else Color.LightGray,
                                                fontSize = 8.sp,
                                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                                                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                                                modifier = Modifier.padding(vertical = 9.dp, horizontal = 2.dp)
                                            )
                                        }
                                    }
                                    repeat(6 - group.size) {
                                        Spacer(Modifier.weight(1f))
                                    }
                                }
                            }
                        }

                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            val workspaceStats = listOf(
                                Triple(agentTasks.size, if (english) "TOTAL" else "المجموع", cyan),
                                Triple(agentTasks.count { it.status == "COMPLETED" }, if (english) "DONE" else "مكتملة", Color(0xFF62D99A)),
                                Triple(agentTasks.count { it.status == "RUNNING" }, if (english) "RUNNING" else "جارية", Color(0xFFFFC857)),
                                Triple(agentTasks.count { it.status == "PENDING_APPROVAL" }, if (english) "WAITING" else "تنتظر", Color(0xFFFFB45C))
                            )
                            workspaceStats.forEach { stat ->
                                Surface(
                                    color = panel,
                                    shape = RoundedCornerShape(9.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Column(Modifier.padding(7.dp)) {
                                        Text(
                                            stat.first.toString(),
                                            color = stat.third,
                                            fontSize = 18.sp,
                                            fontWeight = FontWeight.Black
                                        )
                                        Text(stat.second, color = Color.White, fontSize = 8.sp)
                                    }
                                }
                            }
                        }

                        if (workspaceLoading) {
                            Text(
                                if (english) "Loading agent workspace..."
                                else "جاري تحميل مساحة عمل الوكيل...",
                                color = cyan,
                                fontSize = 10.sp
                            )
                        }

                        if (workspaceError.isNotBlank()) {
                            Text(
                                workspaceError,
                                color = Color(0xFFFF8888),
                                fontSize = 10.sp
                            )
                        }

                        Text(
                            if (english) "WORKSPACE TASKS" else "مهام الوكيل المحدد",
                            color = cyan,
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp
                        )

                        if (agentTasks.isEmpty()) {
                            Text(
                                if (english) "No tasks assigned to this agent yet"
                                else "لا توجد مهام مسجلة لهذا الوكيل حالياً",
                                color = Color.LightGray,
                                fontSize = 10.sp
                            )
                        }

                        agentTasks.take(8).forEach { task ->
                            Surface(
                                color = Color(0xFF142A3D),
                                shape = RoundedCornerShape(9.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(Modifier.padding(8.dp)) {
                                    Text(
                                        task.status,
                                        color = cyan,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 9.sp
                                    )
                                    Text(
                                        task.message.take(180),
                                        color = Color.White,
                                        fontSize = 10.sp
                                    )
                                    task.result?.takeIf { it.isNotBlank() }?.let {
                                        Text(it.take(260), color = Color(0xFFB9DCCB), fontSize = 9.sp)
                                    }
                                    task.error?.takeIf { it.isNotBlank() }?.let {
                                        Text(it.take(160), color = Color(0xFFFF8888), fontSize = 9.sp)
                                    }
                                }
                            }
                        }

                        Text(
                            if (english) "RECENT TASKS" else "آخر المهام",
                            color = cyan,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )

                        if (liveTasks.isEmpty() && tasksError.isBlank()) {
                            Text(
                                if (english) "No tasks yet" else "لا توجد مهام مسجلة حالياً",
                                color = Color.LightGray,
                                fontSize = 10.sp
                            )
                        }

                        liveTasks.take(4).forEach { task ->
                            Surface(
                                color = Color(0xFF142A3D),
                                shape = RoundedCornerShape(9.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(Modifier.padding(8.dp)) {
                                    Text(
                                        task.message.take(90),
                                        color = Color.White,
                                        fontSize = 10.sp
                                    )
                                    Text(
                                        "${task.agentId} • ${task.status}",
                                        color = cyan,
                                        fontSize = 9.sp
                                    )
                                    if (!task.result.isNullOrBlank()) {
                                        Text(
                                            task.result.take(180),
                                            color = Color(0xFFB9DCCB),
                                            fontSize = 9.sp
                                        )
                                    }
                                    if (!task.error.isNullOrBlank()) {
                                        Text(
                                            task.error.take(140),
                                            color = Color(0xFFFF8888),
                                            fontSize = 9.sp
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(Modifier.height(12.dp))

                        Text(
                            if (english) "AUDIT LOG • RECENT EVENTS"
                            else "سجل العمليات • آخر الأحداث",
                            color = cyan,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )

                        if (auditError.isNotBlank()) {
                            Text(auditError, color = Color(0xFFFF8888), fontSize = 10.sp)
                        }

                        if (auditEntries.isEmpty() && auditError.isBlank()) {
                            Text(
                                if (english) "No audit events available"
                                else "لا توجد أحداث مسجلة حالياً",
                                color = Color.LightGray,
                                fontSize = 10.sp
                            )
                        }

                        auditEntries.take(10).forEach { entry ->
                            Surface(
                                color = Color(0xFF142A3D),
                                shape = RoundedCornerShape(9.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(Modifier.padding(9.dp)) {
                                    Text(
                                        entry.action,
                                        color = cyan,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 10.sp
                                    )
                                    Text(
                                        if (english) "Task: ${entry.taskId}"
                                        else "رقم المهمة: ${entry.taskId}",
                                        color = Color.White,
                                        fontSize = 9.sp
                                    )
                                    if (!entry.details.isNullOrBlank()) {
                                        Text(
                                            entry.details,
                                            color = Color.LightGray,
                                            fontSize = 9.sp
                                        )
                                    }
                                    Text(
                                        entry.timestamp,
                                        color = Color(0xFF8AA6B8),
                                        fontSize = 8.sp
                                    )
                                }
                            }
                        }

                        Spacer(Modifier.height(12.dp))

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
                                    if (english) "Provider keys are configured when shown above; live connectivity is confirmed only after a successful AI request."
                                    else "الحالة أعلاه كتبيّن واش مفاتيح المزودين مهيأة؛ الاتصال الفعلي كيتأكد غير من بعد نجاح طلب ذكاء اصطناعي.",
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
private fun NovatrixHomeScreen(
    english: Boolean,
    onLanguage: () -> Unit,
    onCEO: () -> Unit,
    onDepartment: (String) -> Unit,
    onHome: () -> Unit,
    onTeam: () -> Unit,
    onTasks: () -> Unit,
    onMonitoring: () -> Unit
) {
    val departmentIcons = listOf(
        "🏢", "🔬", "💻", "📈", "🎨", "💼"
    )

    val departmentDescriptions = if (english) {
        listOf(
            "Leadership & strategy",
            "Research & intelligence",
            "Software & engineering",
            "Growth & sales",
            "Design & media",
            "Finance & support"
        )
    } else {
        listOf(
            "القيادة والاستراتيجية",
            "البحث والمعلومات",
            "البرمجة والهندسة",
            "النمو والمبيعات",
            "التصميم والإنتاج",
            "المالية والدعم"
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(navy)
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(
                    androidx.compose.foundation.rememberScrollState()
                )
                .padding(horizontal = 15.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(13.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        "NOVATRIX AI",
                        color = cyan,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Black
                    )
                    Text(
                        if (english) "AUTONOMOUS AI COMPANY"
                        else "شركة الذكاء الاصطناعي المتكاملة",
                        color = Color(0xFF9CB7C9),
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                TextButton(onClick = onLanguage) {
                    Text(
                        if (english) "العربية" else "ENGLISH",
                        color = cyan,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = Color(0xFF0D2639),
                shape = RoundedCornerShape(12.dp),
                border = androidx.compose.foundation.BorderStroke(
                    1.dp, Color(0xFF1C5069)
                )
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(
                        horizontal = 12.dp, vertical = 9.dp
                    ),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("◆", color = cyan, fontSize = 12.sp)
                        Spacer(Modifier.width(7.dp))
                        Text(
                            if (english) "COMMAND CENTER"
                            else "مركز قيادة NOVATRIX",
                            color = Color.White,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Text(
                        if (english) "AI WORKSPACE" else "بيئة العمل الذكية",
                        color = Color(0xFF8FC8D8),
                        fontSize = 9.sp
                    )
                }
            }

            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = Color(0xFF0B2034),
                shape = RoundedCornerShape(18.dp),
                border = androidx.compose.foundation.BorderStroke(
                    1.dp, Color(0xFF42D7E8).copy(alpha = 0.45f)
                )
            ) {
                Column(
                    modifier = Modifier.padding(13.dp),
                    verticalArrangement = Arrangement.spacedBy(11.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            if (english) "LIVE COMPANY DASHBOARD"
                            else "لوحة قيادة الشركة المباشرة",
                            color = cyan,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Black
                        )
                        Text(
                            "● ONLINE",
                            color = Color(0xFF65DDA5),
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = onCEO,
                            modifier = Modifier.weight(1f).height(48.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFF087D9B)
                            ),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(
                                if (english) "CEO CONTROL" else "لوحة المدير",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        OutlinedButton(
                            onClick = onTeam,
                            modifier = Modifier.weight(1f).height(48.dp),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(
                                if (english) "TEAM" else "الفريق",
                                color = cyan,
                                fontSize = 10.sp
                            )
                        }

                        OutlinedButton(
                            onClick = onTasks,
                            modifier = Modifier.weight(1f).height(48.dp),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(
                                if (english) "TASKS" else "المهام",
                                color = cyan,
                                fontSize = 10.sp
                            )
                        }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf(
                    Triple("18", if (english) "AI AGENTS" else "موظف ذكي", cyan),
                    Triple("06", if (english) "DEPARTMENTS" else "أقسام", Color(0xFF65DDA5)),
                    Triple("02", if (english) "LANGUAGES" else "لغات", Color(0xFFFFC857))
                ).forEach { stat ->
                    Surface(
                        modifier = Modifier.weight(1f),
                        color = Color(0xFF0B2034),
                        shape = RoundedCornerShape(15.dp),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp, stat.third.copy(alpha = 0.45f)
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 15.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                stat.first,
                                color = stat.third,
                                fontSize = 23.sp,
                                fontWeight = FontWeight.Black
                            )
                            Text(
                                stat.second,
                                color = Color.LightGray,
                                fontSize = 9.sp
                            )
                        }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    if (english) "COMPANY DEPARTMENTS"
                    else "أقسام الشركة",
                    color = cyan,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Black
                )
                Text(
                    "06 DIVISIONS",
                    color = Color(0xFF42D7E8),
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            departments.indices.toList().chunked(2).forEach { rowIndexes ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    rowIndexes.forEach { index ->
                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .height(150.dp)
                                .clickable {
                                    onDepartment(departments[index])
                                },
                            color = Color(0xFF0B2034),
                            shape = RoundedCornerShape(16.dp),
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                Color(0xFF42D7E8).copy(alpha = 0.28f)
                            )
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(7.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(
                                        color = Color(0xFF42D7E8).copy(alpha = 0.12f),
                                        shape = RoundedCornerShape(10.dp)
                                    ) {
                                        Text(
                                            departmentIcons[index],
                                            modifier = Modifier.padding(
                                                horizontal = 9.dp,
                                                vertical = 6.dp
                                            ),
                                            fontSize = 21.sp
                                        )
                                    }
                                    Text(
                                        "›",
                                        color = cyan,
                                        fontSize = 23.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Text(
                                    if (english) listOf(
                                        "LEADERSHIP", "RESEARCH", "TECHNOLOGY",
                                        "MARKETING", "CREATIVE", "FINANCE"
                                    )[index] else departments[index],
                                    color = Color.White,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Black,
                                    maxLines = 1
                                )
                                Text(
                                    departmentDescriptions[index],
                                    color = Color(0xFF9DB8C8),
                                    fontSize = 9.sp,
                                    maxLines = 2
                                )
                                Spacer(Modifier.weight(1f))
                                Text(
                                    if (english) "●  3 AI EMPLOYEES"
                                    else "●  3 موظفين ذكاء اصطناعي",
                                    color = cyan,
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                    if (rowIndexes.size == 1) {
                        Spacer(Modifier.weight(1f))
                    }
                }
            }

            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = Color(0xFF0B2034),
                shape = RoundedCornerShape(18.dp),
                border = androidx.compose.foundation.BorderStroke(
                    1.dp, Color(0xFF42D7E8).copy(alpha = 0.4f)
                )
            ) {
                Column(
                    modifier = Modifier.padding(15.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            if (english) "OPERATIONS CENTER"
                            else "مركز عمليات الشركة",
                            color = cyan,
                            fontWeight = FontWeight.Black,
                            fontSize = 14.sp
                        )
                        Text(
                            "● LIVE",
                            color = Color(0xFF65DDA5),
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Text(
                        if (english)
                            "Track tasks, agent activity, approvals and executive decisions."
                        else
                            "تابع المهام، نشاط الموظفين، الموافقات وقرارات المدير التنفيذي.",
                        color = Color.LightGray,
                        fontSize = 10.sp
                    )

                    OutlinedButton(
                        onClick = onMonitoring,
                        modifier = Modifier.fillMaxWidth().height(46.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            if (english) "OPEN LIVE MONITOR"
                            else "فتح المراقبة المباشرة",
                            color = cyan
                        )
                    }
                }
            }
        }

        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = Color(0xFF0B1B2B),
            shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(horizontal = 3.dp, vertical = 5.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                listOf(
                    Triple("⌂", if (english) "HOME" else "الرئيسية", onHome),
                    Triple("♙", if (english) "TEAM" else "الفريق", onTeam),
                    Triple("▤", if (english) "TASKS" else "المهام", onTasks),
                    Triple("◉", if (english) "MONITOR" else "المراقبة", onMonitoring)
                ).forEachIndexed { index, item ->
                    TextButton(
                        onClick = item.third,
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                item.first,
                                color = if (index == 0) cyan else Color.LightGray,
                                fontSize = 19.sp
                            )
                            Text(
                                item.second,
                                color = if (index == 0) cyan else Color.White,
                                fontSize = 9.sp,
                                fontWeight = if (index == 0)
                                    FontWeight.Bold else FontWeight.Normal
                            )
                        }
                    }
                }
            }
        }
    }
}


@Composable
private fun NovatrixBottomNav(
    english: Boolean,
    activeTab: String,
    onNavigate: (String) -> Unit
) {
    Surface(
        color = Color(0xFF0B1B2B),
        shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)
    ) {
        Row(
            Modifier.fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 3.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            listOf(
                Triple("home", "⌂", if (english) "HOME" else "الرئيسية"),
                Triple("team", "♙", if (english) "TEAM" else "الفريق"),
                Triple("tasks", "▤", if (english) "TASKS" else "المهام"),
                Triple("monitor", "◉", if (english) "MONITOR" else "المراقبة")
            ).forEach { item ->
                val selected = activeTab == item.first

                TextButton(
                    onClick = { onNavigate(item.first) },
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 3.dp, vertical = 2.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = androidx.compose.material.ButtonDefaults.textButtonColors(
                        backgroundColor = if (selected)
                            Color(0xFF16394A) else Color.Transparent
                    )
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            item.second,
                            color = if (selected) cyan else Color.LightGray,
                            fontSize = 19.sp
                        )
                        Text(
                            item.third,
                            color = if (selected) cyan else Color.White,
                            fontSize = 9.sp,
                            fontWeight = if (selected)
                                FontWeight.Bold else FontWeight.Normal
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun NovatrixTeamScreen(
    english: Boolean,
    onAgent: (Agent) -> Unit,
    onNavigate: (String) -> Unit
) {
    val departmentColors = listOf(
        Color(0xFF42D7E8),
        Color(0xFF70A9FF),
        Color(0xFF9B8CFF),
        Color(0xFFFFB86B),
        Color(0xFFFF83B5),
        Color(0xFF65D6A5)
    )

    Column(
        Modifier
            .fillMaxSize()
            .background(navy)
    ) {
        Column(
            Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 15.dp, vertical = 14.dp)
        ) {
            Row(
                Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        "NOVATRIX / ${if (english) "TEAM" else "الفريق"}",
                        color = cyan,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        if (english) "AI WORKFORCE"
                        else "القوة العاملة الذكية",
                        color = Color.White,
                        fontSize = 23.sp,
                        fontWeight = FontWeight.Black
                    )
                    Text(
                        if (english) "Your intelligent company workforce"
                        else "إدارة جميع موظفي الشركة الذكية",
                        color = Color.LightGray,
                        fontSize = 10.sp
                    )
                }

                Surface(
                    color = Color(0xFF12364B),
                    shape = RoundedCornerShape(14.dp),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp, Color(0xFF28718A)
                    )
                ) {
                    Column(
                        Modifier.padding(horizontal = 13.dp, vertical = 9.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            "${agents.size}",
                            color = cyan,
                            fontSize = 23.sp,
                            fontWeight = FontWeight.Black
                        )
                        Text(
                            if (english) "AGENTS" else "موظف",
                            color = Color.White,
                            fontSize = 8.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(Modifier.height(14.dp))

            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = Color(0xFF10243A),
                shape = RoundedCornerShape(15.dp),
                border = androidx.compose.foundation.BorderStroke(
                    1.dp, Color(0xFF1C5069)
                )
            ) {
                Row(
                    Modifier.padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceAround,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            "${agents.size}",
                            color = cyan,
                            fontSize = 19.sp,
                            fontWeight = FontWeight.Black
                        )
                        Text(
                            if (english) "AI EMPLOYEES" else "موظف ذكي",
                            color = Color.LightGray,
                            fontSize = 8.sp
                        )
                    }
                    Surface(
                        Modifier.width(1.dp).height(30.dp),
                        color = Color(0xFF31536A)
                    ) {}
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            "${departments.size}",
                            color = Color(0xFF70A9FF),
                            fontSize = 19.sp,
                            fontWeight = FontWeight.Black
                        )
                        Text(
                            if (english) "DEPARTMENTS" else "أقسام",
                            color = Color.LightGray,
                            fontSize = 8.sp
                        )
                    }
                    Surface(
                        Modifier.width(1.dp).height(30.dp),
                        color = Color(0xFF31536A)
                    ) {}
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            "AI",
                            color = Color(0xFF65D6A5),
                            fontSize = 19.sp,
                            fontWeight = FontWeight.Black
                        )
                        Text(
                            if (english) "WORKSPACES" else "مساحات العمل",
                            color = Color.LightGray,
                            fontSize = 8.sp
                        )
                    }
                }
            }

            Spacer(Modifier.height(14.dp))

            Row(
                Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    if (english) "DEPARTMENT DIRECTORY"
                    else "دليل أقسام الشركة",
                    color = Color.White,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    if (english) "SELECT AN AGENT  ›"
                    else "اختر موظفاً لفتح مساحة عمله  ›",
                    color = cyan,
                    fontSize = 8.sp
                )
            }

            Spacer(Modifier.height(8.dp))

            LazyColumn(
                modifier = Modifier.fillMaxWidth().weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(departments) { department ->
                    val departmentAgents =
                        agents.filter { it.dept == department }
                    val departmentIndex =
                        departments.indexOf(department).coerceAtLeast(0)
                    val accent =
                        departmentColors[departmentIndex % departmentColors.size]

                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        color = Color(0xFF0D1E30),
                        shape = RoundedCornerShape(16.dp),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp, Color(0xFF1B3C53)
                        )
                    ) {
                        Column(Modifier.padding(11.dp)) {
                            Row(
                                Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    color = accent.copy(alpha = 0.15f),
                                    shape = RoundedCornerShape(9.dp)
                                ) {
                                    Text(
                                        "0${departmentIndex + 1}",
                                        modifier = Modifier.padding(
                                            horizontal = 10.dp,
                                            vertical = 7.dp
                                        ),
                                        color = accent,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Black
                                    )
                                }

                                Spacer(Modifier.width(10.dp))

                                Text(
                                    if (english) department.uppercase()
                                    else department,
                                    modifier = Modifier.weight(1f),
                                    color = Color.White,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )

                                Text(
                                    "${departmentAgents.size} " +
                                        if (english) "AGENTS" else "موظفين",
                                    color = accent,
                                    fontSize = 8.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Spacer(Modifier.height(9.dp))

                            departmentAgents.forEachIndexed { index, agent ->
                                if (index > 0) {
                                    Spacer(Modifier.height(7.dp))
                                }

                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { onAgent(agent) },
                                    color = Color(0xFF10283D),
                                    shape = RoundedCornerShape(14.dp),
                                    border = androidx.compose.foundation.BorderStroke(
                                        1.dp, accent.copy(alpha = 0.35f)
                                    )
                                ) {
                                    Row(
                                        Modifier.padding(
                                            horizontal = 12.dp,
                                            vertical = 11.dp
                                        ),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Surface(
                                            color = accent.copy(alpha = 0.17f),
                                            shape = RoundedCornerShape(10.dp)
                                        ) {
                                            Text(
                                                agent.name.take(1).uppercase(),
                                                modifier = Modifier.padding(
                                                    horizontal = 12.dp,
                                                    vertical = 10.dp
                                                ),
                                                color = accent,
                                                fontSize = 16.sp,
                                                fontWeight = FontWeight.Black
                                            )
                                        }

                                        Spacer(Modifier.width(11.dp))

                                        Column(Modifier.weight(1f)) {
                                            Text(
                                                if (english) agent.en else agent.ar,
                                                color = Color.White,
                                                fontSize = 12.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Spacer(Modifier.height(3.dp))
                                            Text(
                                                agent.name,
                                                color = Color(0xFF91AABD),
                                                fontSize = 9.sp
                                            )
                                            Spacer(Modifier.height(4.dp))
                                            Text(
                                                if (english) "AI SPECIALIST"
                                                else "موظف ذكاء اصطناعي",
                                                color = accent,
                                                fontSize = 8.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }

                                        Text(
                                            "›",
                                            color = accent,
                                            fontSize = 25.sp,
                                            fontWeight = FontWeight.Light
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        NovatrixBottomNav(english, "team", onNavigate)
    }
}

@Composable
private fun NovatrixTasksScreen(
    english: Boolean,
    onNavigate: (String) -> Unit
) {
    var tasks by remember { mutableStateOf<List<NovatrixTask>>(emptyList()) }
    var loading by remember { mutableStateOf(true) }
    var error by remember { mutableStateOf("") }
    var refreshKey by remember { mutableIntStateOf(0) }

    LaunchedEffect(refreshKey) {
        loading = true
        try {
            tasks = loadNovatrixTasks()
            error = ""
        } catch (e: Exception) {
            error = e.message ?: "Tasks connection failed"
        } finally {
            loading = false
        }
    }

    Column(Modifier.fillMaxSize().background(navy)) {
        Column(
            Modifier.weight(1f).fillMaxWidth()
                .padding(horizontal = 15.dp, vertical = 14.dp)
        ) {
            Text(
                if (english) "COMPANY TASKS" else "مهام الشركة",
                color = cyan,
                fontSize = 22.sp,
                fontWeight = FontWeight.Black
            )
            Text(
                if (english) "${tasks.size} RECORDED TASKS"
                else "${tasks.size} مهمة مسجلة",
                color = Color.LightGray,
                fontSize = 10.sp
            )
            Spacer(Modifier.height(8.dp))

            Button(
                onClick = { if (!loading) refreshKey++ },
                enabled = !loading,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF123B59),
                    contentColor = Color.White
                )
            ) {
                Text(
                    if (loading) "LOADING..."
                    else if (english) "REFRESH TASKS  ↻"
                    else "تحديث المهام  ↻",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.height(12.dp))

            if (loading) {
                CircularProgressIndicator(color = cyan)
            } else if (error.isNotBlank()) {
                Text(error, color = Color(0xFFFF8888), fontSize = 12.sp)
            } else if (tasks.isEmpty()) {
                Text(
                    if (english) "No tasks recorded yet."
                    else "ما كايناش مهام مسجلة حالياً.",
                    color = Color.LightGray
                )
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(9.dp)) {
                    items(tasks) { task ->
                        val statusColor = when (task.status) {
                            "COMPLETED" -> Color(0xFF62D99A)
                            "PENDING_APPROVAL" -> Color(0xFFFFC857)
                            "FAILED", "REJECTED" -> Color(0xFFFF7777)
                            else -> cyan
                        }

                        Surface(
                            color = Color(0xFF10283D),
                            shape = RoundedCornerShape(15.dp),
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp, statusColor.copy(alpha = 0.42f)
                            ),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(Modifier.padding(13.dp)) {
                                Text(
                                    task.message,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp
                                )
                                Spacer(Modifier.height(7.dp))
                                Text(
                                    "Agent: ${task.agentId}",
                                    color = Color.LightGray,
                                    fontSize = 10.sp
                                )
                                Text(
                                    "ID: ${task.id}",
                                    color = Color(0xFF8AA6B8),
                                    fontSize = 9.sp
                                )
                                Text(
                                    task.status,
                                    color = statusColor,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 11.sp
                                )
                                if (!task.result.isNullOrBlank()) {
                                    Text(
                                        task.result,
                                        color = Color(0xFFB7CAD8),
                                        fontSize = 10.sp
                                    )
                                }
                                if (!task.error.isNullOrBlank()) {
                                    Text(
                                        task.error,
                                        color = Color(0xFFFF8888),
                                        fontSize = 10.sp
                                    )
                                }
                                if (task.approvalRequired) {
                                    Text(
                                        if (english) "OWNER APPROVAL REQUIRED"
                                        else "تتطلب موافقة المالك",
                                        color = Color(0xFFFFC857),
                                        fontSize = 10.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
        NovatrixBottomNav(english, "tasks", onNavigate)
    }
}

@Composable
private fun NovatrixMonitorScreen(
    english: Boolean,
    onNavigate: (String) -> Unit
) {
    var data by remember { mutableStateOf<JSONObject?>(null) }
    var loading by remember { mutableStateOf(true) }
    var error by remember { mutableStateOf("") }
    var refreshKey by remember { mutableIntStateOf(0) }

    LaunchedEffect(refreshKey) {
        loading = true
        try {
            data = loadNovatrixMonitoring()
            error = ""
        } catch (e: Exception) {
            error = e.message ?: "Monitoring connection failed"
        } finally {
            loading = false
        }
    }

    Column(Modifier.fillMaxSize().background(navy)) {
        Column(
            Modifier.weight(1f).fillMaxWidth()
                .verticalScroll(androidx.compose.foundation.rememberScrollState())
                .padding(horizontal = 15.dp, vertical = 14.dp)
        ) {
            Text(
                if (english) "LIVE MONITORING" else "المراقبة المباشرة",
                color = cyan,
                fontSize = 22.sp,
                fontWeight = FontWeight.Black
            )
            Text(
                if (english) "NOVATRIX AI SYSTEM STATUS"
                else "حالة نظام NOVATRIX AI",
                color = Color.LightGray,
                fontSize = 10.sp
            )
            Button(
                onClick = { if (!loading) refreshKey++ },
                enabled = !loading,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF123B59),
                    contentColor = Color.White
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    if (loading) "LOADING..."
                    else if (english) "REFRESH MONITORING  ↻"
                    else "تحديث المراقبة  ↻",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.height(14.dp))

            if (loading) {
                CircularProgressIndicator(color = cyan)
            } else if (error.isNotBlank()) {
                Surface(
                    color = Color(0xFF10243A),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        error,
                        color = Color(0xFFFF8888),
                        modifier = Modifier.padding(14.dp)
                    )
                }
            } else {
                val dashboard = data?.opt("dashboard")
                Surface(
                    color = Color(0xFF10243A),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(14.dp)) {
                        Text(
                            if (english) "DASHBOARD DATA"
                            else "بيانات لوحة المراقبة",
                            color = cyan,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(10.dp))
                        val stats = dashboard as? JSONObject
                        val total = stats?.optInt("totalTasks", 0) ?: 0
                        val active = stats?.optInt("activeTasks", 0) ?: 0
                        val pending = stats?.optInt("pendingApproval", 0) ?: 0
                        val rate = stats?.optDouble("successRate", 0.0) ?: 0.0
                        val rateText = "${if (rate <= 1.0) (rate * 100).toInt() else rate.toInt()}%"

                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                MonitorMetricCard(
                                    if (english) "TOTAL TASKS" else "مجموع المهام",
                                    total.toString(), cyan, Modifier.weight(1f)
                                )
                                MonitorMetricCard(
                                    if (english) "ACTIVE TASKS" else "المهام النشيطة",
                                    active.toString(), Color(0xFF4CC9F0),
                                    Modifier.weight(1f)
                                )
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                MonitorMetricCard(
                                    if (english) "PENDING APPROVAL" else "في انتظار الموافقة",
                                    pending.toString(), Color(0xFFFFB74D),
                                    Modifier.weight(1f)
                                )
                                MonitorMetricCard(
                                    if (english) "SUCCESS RATE" else "نسبة النجاح",
                                    rateText, Color(0xFF66D9A5),
                                    Modifier.weight(1f)
                                )
                            }
                        }

                        Spacer(Modifier.height(18.dp))
                        Text(
                            if (english) "TASK STATUS BREAKDOWN"
                            else "توزيع حالات المهام",
                            color = cyan,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Black
                        )
                        Spacer(Modifier.height(10.dp))

                        val statuses = stats?.optJSONObject("statuses")
                        val statusItems = listOf(
                            Triple("COMPLETED", if (english) "Completed" else "مكتملة", Color(0xFF66D9A5)),
                            Triple("RUNNING", if (english) "Running" else "قيد التنفيذ", Color(0xFF4CC9F0)),
                            Triple("QUEUED", if (english) "Queued" else "في الانتظار", Color(0xFFFFB74D)),
                            Triple("PENDING_APPROVAL", if (english) "Approval" else "تنتظر الموافقة", Color(0xFFFFCC80)),
                            Triple("FAILED", if (english) "Failed" else "فاشلة", Color(0xFFFF7777)),
                            Triple("REJECTED", if (english) "Rejected" else "مرفوضة", Color(0xFFB39DDB))
                        )

                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            statusItems.forEach { item ->
                                MonitorStatusRow(
                                    item.second,
                                    statuses?.optInt(item.first, 0) ?: 0,
                                    item.third
                                )
                            }
                        }

                        val orchestrations = data?.optJSONArray("orchestrations")

                        // Company Intelligence: aggregate execution signals.
                        var intelligenceQualityTotal = 0.0
                        var intelligenceQualityCount = 0
                        var intelligenceRetries = 0

                        if (orchestrations != null) {
                            for (i in 0 until orchestrations.length()) {
                                val tasks = orchestrations.optJSONObject(i)
                                    ?.optJSONArray("tasks") ?: continue

                                for (j in 0 until tasks.length()) {
                                    val task = tasks.optJSONObject(j) ?: continue

                                    intelligenceRetries += task.optInt("retryCount", 0)

                                    if (task.has("qualityScore") &&
                                        !task.isNull("qualityScore")) {
                                        intelligenceQualityTotal +=
                                            task.optDouble("qualityScore", 0.0)
                                        intelligenceQualityCount++
                                    }
                                }
                            }
                        }

                        val intelligenceAverageQuality =
                            if (intelligenceQualityCount > 0)
                                (intelligenceQualityTotal /
                                    intelligenceQualityCount).toInt()
                            else 0

                        val intelligenceFailed =
                            (statuses?.optInt("FAILED", 0) ?: 0) +
                            (statuses?.optInt("REJECTED", 0) ?: 0)

                        val intelligenceHealth = when {
                            intelligenceFailed > 0 ->
                                if (english) "NEEDS ATTENTION" else "يحتاج الانتباه"
                            pending > 0 ->
                                if (english) "AWAITING APPROVAL" else "ينتظر الموافقة"
                            else ->
                                if (english) "OPERATIONAL" else "يعمل بشكل طبيعي"
                        }

                        Spacer(Modifier.height(20.dp))
                        Column(
                            modifier = Modifier.fillMaxWidth()
                                .background(
                                    Color(0xFF10283D),
                                    RoundedCornerShape(14.dp)
                                )
                                .padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                if (english) "COMPANY INTELLIGENCE"
                                else "ذكاء الشركة",
                                color = cyan,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Black
                            )

                            Text(
                                intelligenceHealth,
                                color = if (intelligenceFailed > 0)
                                    Color(0xFFFF9999)
                                else if (pending > 0)
                                    Color(0xFFFFB74D)
                                else Color(0xFF66D9A5),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                MonitorMetricCard(
                                    if (english) "CEO RUNS" else "عمليات CEO",
                                    (orchestrations?.length() ?: 0).toString(),
                                    cyan,
                                    Modifier.weight(1f)
                                )
                                MonitorMetricCard(
                                    if (english) "AVG QUALITY" else "متوسط الجودة",
                                    if (intelligenceQualityCount > 0)
                                        "$intelligenceAverageQuality%"
                                    else "--",
                                    Color(0xFF66D9A5),
                                    Modifier.weight(1f)
                                )
                            }

                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                MonitorMetricCard(
                                    if (english) "RETRIES" else "إعادات المحاولة",
                                    intelligenceRetries.toString(),
                                    Color(0xFFFFB74D),
                                    Modifier.weight(1f)
                                )
                                MonitorMetricCard(
                                    if (english) "FAILED" else "فاشلة",
                                    intelligenceFailed.toString(),
                                    Color(0xFFFF7777),
                                    Modifier.weight(1f)
                                )
                            }
                        }

                        val agentPerformance = linkedMapOf<String, IntArray>()

                        if (orchestrations != null) {
                            for (i in 0 until orchestrations.length()) {
                                val tasks = orchestrations.optJSONObject(i)
                                    ?.optJSONArray("tasks") ?: continue
                                for (j in 0 until tasks.length()) {
                                    val task = tasks.optJSONObject(j) ?: continue
                                    val agent = task.optString("agentId", "Unknown")
                                    val values = agentPerformance.getOrPut(agent) {
                                        intArrayOf(0, 0, 0)
                                    }
                                    values[0]++
                                    when (task.optString("status").uppercase()) {
                                        "COMPLETED" -> values[1]++
                                        "FAILED", "REJECTED" -> values[2]++
                                    }
                                }
                            }
                        }

                        if (agentPerformance.isNotEmpty()) {
                            Spacer(Modifier.height(20.dp))
                            Text(
                                if (english) "AGENT PERFORMANCE ANALYTICS"
                                else "تحليل أداء الوكلاء",
                                color = cyan,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Black
                            )
                            Spacer(Modifier.height(10.dp))

                            Column(verticalArrangement = Arrangement.spacedBy(9.dp)) {
                                agentPerformance.entries
                                    .sortedByDescending { it.value[0] }
                                    .take(8)
                                    .forEach { entry ->
                                        val values = entry.value
                                        val rate = if (values[0] > 0)
                                            values[1] * 100 / values[0] else 0

                                        Column(
                                            modifier = Modifier.fillMaxWidth()
                                                .background(
                                                    Color(0xFF10283D),
                                                    RoundedCornerShape(10.dp)
                                                )
                                                .padding(11.dp),
                                            verticalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                Text(
                                                    entry.key,
                                                    color = Color.White,
                                                    fontSize = 11.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    modifier = Modifier.weight(1f)
                                                )
                                                Text(
                                                    "$rate%",
                                                    color = if (rate >= 75)
                                                        Color(0xFF66D9A5)
                                                    else Color(0xFFFFB74D),
                                                    fontSize = 12.sp,
                                                    fontWeight = FontWeight.Black
                                                )
                                            }

                                            Box(
                                                Modifier.fillMaxWidth()
                                                    .height(6.dp)
                                                    .background(
                                                        Color(0xFF263F52),
                                                        RoundedCornerShape(5.dp)
                                                    )
                                            ) {
                                                Box(
                                                    Modifier.fillMaxWidth(rate / 100f)
                                                        .height(6.dp)
                                                        .background(
                                                            Color(0xFF42D7E8),
                                                            RoundedCornerShape(5.dp)
                                                        )
                                                )
                                            }

                                            Text(
                                                "${if (english) "Total" else "المجموع"}: ${values[0]}  |  " +
                                                "${if (english) "Completed" else "ناجحة"}: ${values[1]}  |  " +
                                                "${if (english) "Failed" else "فاشلة"}: ${values[2]}",
                                                color = Color(0xFFB8CBD8),
                                                fontSize = 9.sp
                                            )
                                        }
                                    }
                            }
                        }

                        Spacer(Modifier.height(20.dp))

                        val departmentPerformance = linkedMapOf<String, IntArray>()
                        departments.forEach {
                            departmentPerformance[it] = intArrayOf(0, 0, 0)
                        }

                        val agentDepartments = mapOf(
                            "ceo" to departments[0],
                            "strategy" to departments[0],
                            "operations" to departments[0],
                            "research" to departments[1],
                            "data_analyst" to departments[1],
                            "intelligence" to departments[1],
                            "programmer" to departments[2],
                            "architect" to departments[2],
                            "qa" to departments[2],
                            "marketing" to departments[3],
                            "ads" to departments[3],
                            "sales" to departments[3],
                            "writer" to departments[4],
                            "designer" to departments[4],
                            "video" to departments[4],
                            "finance" to departments[5],
                            "customer_support" to departments[5],
                            "business_development" to departments[5]
                        )

                        if (orchestrations != null) {
                            for (i in 0 until orchestrations.length()) {
                                val tasks = orchestrations.optJSONObject(i)
                                    ?.optJSONArray("tasks") ?: continue

                                for (j in 0 until tasks.length()) {
                                    val task = tasks.optJSONObject(j) ?: continue
                                    val agentId = task.optString("agentId", "")
                                    val department = agentDepartments[agentId] ?: continue
                                    val values = departmentPerformance[department] ?: continue

                                    values[0]++
                                    when (task.optString("status").uppercase()) {
                                        "COMPLETED" -> values[1]++
                                        "FAILED", "REJECTED" -> values[2]++
                                    }
                                }
                            }
                        }

                        Spacer(Modifier.height(20.dp))
                        Text(
                            if (english) "DEPARTMENT PERFORMANCE"
                            else "أداء الأقسام",
                            color = cyan,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Black
                        )
                        Spacer(Modifier.height(10.dp))

                        departments.chunked(2).forEach { departmentRow ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(9.dp)
                            ) {
                                departmentRow.forEach { department ->
                                    val values = departmentPerformance[department]
                                        ?: intArrayOf(0, 0, 0)
                                    val finished = values[1] + values[2]
                                    val rate = if (finished > 0)
                                        values[1] * 100 / finished else 0

                                    Column(
                                        modifier = Modifier.weight(1f)
                                            .background(
                                                Color(0xFF10283D),
                                                RoundedCornerShape(12.dp)
                                            )
                                            .padding(10.dp),
                                        verticalArrangement = Arrangement.spacedBy(7.dp)
                                    ) {
                                        Text(
                                            if (english) {
                                                when (department) {
                                                    departments[0] -> "Leadership"
                                                    departments[1] -> "Research"
                                                    departments[2] -> "Technology"
                                                    departments[3] -> "Marketing"
                                                    departments[4] -> "Creative"
                                                    else -> "Finance & Support"
                                                }
                                            } else department,
                                            color = Color.White,
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold,
                                            maxLines = 2
                                        )

                                        Text(
                                            "${values[0]} ${if (english) "tasks" else "مهمة"}",
                                            color = cyan,
                                            fontSize = 17.sp,
                                            fontWeight = FontWeight.Black
                                        )

                                        Box(
                                            Modifier.fillMaxWidth()
                                                .height(6.dp)
                                                .background(
                                                    Color(0xFF263F52),
                                                    RoundedCornerShape(5.dp)
                                                )
                                        ) {
                                            Box(
                                                Modifier.fillMaxWidth(rate / 100f)
                                                    .height(6.dp)
                                                    .background(
                                                        Color(0xFF42D7E8),
                                                        RoundedCornerShape(5.dp)
                                                    )
                                            )
                                        }

                                        Text(
                                            "$rate% ${if (english) "success" else "نجاح"}",
                                            color = if (rate >= 75)
                                                Color(0xFF66D9A5)
                                            else Color(0xFFFFB74D),
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold
                                        )

                                        Text(
                                            "${if (english) "Done" else "مكتملة"}: ${values[1]}",
                                            color = Color(0xFFB8CBD8),
                                            fontSize = 9.sp
                                        )
                                        Text(
                                            "${if (english) "Failed" else "فاشلة"}: ${values[2]}",
                                            color = Color(0xFFFF9999),
                                            fontSize = 9.sp
                                        )
                                    }
                                }

                                if (departmentRow.size == 1) {
                                    Spacer(Modifier.weight(1f))
                                }
                            }
                            Spacer(Modifier.height(9.dp))
                        }

                        Text(
                            if (english) "ORCHESTRATION MONITOR" else "مراقبة تنسيق CEO",
                            color = cyan,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Black
                        )
                        Spacer(Modifier.height(10.dp))


                        var evaluated = 0
                        var passed = 0
                        var failedQc = 0
                        var scoreTotal = 0.0
                        var scoreCount = 0
                        var retryTotal = 0

                        if (orchestrations != null) {
                            for (i in 0 until orchestrations.length()) {
                                val tasks = orchestrations.optJSONObject(i)
                                    ?.optJSONArray("tasks") ?: continue
                                for (j in 0 until tasks.length()) {
                                    val task = tasks.optJSONObject(j) ?: continue
                                    retryTotal += task.optInt("retryCount", 0)
                                    if (task.has("qualityPassed") || task.has("qualityScore")) {
                                        evaluated++
                                        if (task.has("qualityPassed")) {
                                            if (task.optBoolean("qualityPassed")) passed++
                                            else failedQc++
                                        }
                                    }
                                    if (task.has("qualityScore")) {
                                        scoreTotal += task.optDouble("qualityScore", 0.0)
                                        scoreCount++
                                    }
                                }
                            }
                        }

                        if (evaluated > 0 || retryTotal > 0) {
                            val averageQuality = if (scoreCount > 0)
                                String.format("%.2f", scoreTotal / scoreCount) else "—"

                            Spacer(Modifier.height(18.dp))
                            Text(
                                if (english) "QUALITY CONTROL" else "مراقبة جودة التنفيذ",
                                color = cyan,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Black
                            )
                            Spacer(Modifier.height(10.dp))

                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                    MonitorMetricCard(
                                        if (english) "EVALUATED" else "تم تقييمها",
                                        evaluated.toString(), cyan, Modifier.weight(1f)
                                    )
                                    MonitorMetricCard(
                                        if (english) "PASSED" else "اجتازت",
                                        passed.toString(), Color(0xFF66D9A5),
                                        Modifier.weight(1f)
                                    )
                                }
                                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                    MonitorMetricCard(
                                        if (english) "FAILED QC" else "فشلت الجودة",
                                        failedQc.toString(), Color(0xFFFF7777),
                                        Modifier.weight(1f)
                                    )
                                    MonitorMetricCard(
                                        if (english) "AVG QUALITY" else "متوسط الجودة",
                                        averageQuality, Color(0xFF4CC9F0),
                                        Modifier.weight(1f)
                                    )
                                }
                                MonitorMetricCard(
                                    if (english) "TOTAL RETRIES" else "مجموع إعادة المحاولات",
                                    retryTotal.toString(), Color(0xFFFFB74D),
                                    Modifier.fillMaxWidth()
                                )
                            }
                        }

                        if (orchestrations == null || orchestrations.length() == 0) {
                            Text(
                                if (english) "No orchestration records" else "لا توجد عمليات تنسيق حالياً",
                                color = Color.LightGray,
                                fontSize = 11.sp
                            )
                        } else {
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                for (i in 0 until minOf(orchestrations.length(), 3)) {
                                    val item = orchestrations.optJSONObject(i) ?: continue
                                    val progress = item.optDouble("progress", 0.0)
                                    val progressText = if (progress <= 1.0)
                                        (progress * 100).toInt() else progress.toInt()

                                    MonitorOrchestrationCard(
                                        status = item.optString("status", "UNKNOWN"),
                                        summary = item.optString("summary", ""),
                                        decision = item.optString("ceoDecision", ""),
                                        reason = item.optString("ceoDecisionReason", ""),
                                        progress = progressText,
                                        delegated = item.optInt("totalDelegated", 0),
                                        completed = item.optInt("completed", 0),
                                        failed = item.optInt("failed", 0),
                                        rejected = item.optInt("rejected", 0),
                                        running = item.optInt("running", 0),
                                        queued = item.optInt("queued", 0),
                                        pending = item.optInt("pendingApproval", 0),
                                        report = item.optString("report", ""),
                                        decisionAt = item.optString("ceoDecisionAt", ""),
                                        reportAt = item.optString("reportGeneratedAt", ""),
                                        reportError = item.optString("reportError", ""),
                                        tasks = item.optJSONArray("tasks"),
                                        english = english
                                    )
                                }
                            }
                        }

                        val recentTasks = data?.optJSONArray("recentTasks")

                        Spacer(Modifier.height(20.dp))
                        Text(
                            if (english) "LIVE ACTIVITY FEED" else "النشاط المباشر",
                            color = cyan,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Black
                        )
                        Spacer(Modifier.height(10.dp))

                        if (recentTasks == null || recentTasks.length() == 0) {
                            Text(
                                if (english) "Waiting for activity..." else "في انتظار النشاط...",
                                color = Color.LightGray,
                                fontSize = 10.sp
                            )
                        } else {
                            Column(
                                modifier = Modifier.fillMaxWidth()
                                    .background(Color(0xFF10283D), RoundedCornerShape(12.dp))
                                    .padding(11.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                for (i in 0 until minOf(recentTasks.length(), 5)) {
                                    val activity = recentTasks.optJSONObject(i) ?: continue
                                    val activityStatus = activity.optString("status", "UNKNOWN")
                                    val activityAccent = when (activityStatus.uppercase()) {
                                        "COMPLETED" -> Color(0xFF66D9A5)
                                        "RUNNING" -> Color(0xFF4CC9F0)
                                        "FAILED", "REJECTED" -> Color(0xFFFF7777)
                                        "PENDING_APPROVAL" -> Color(0xFFFFB74D)
                                        else -> Color(0xFF9AB8C8)
                                    }
                                    val activityTime = activity.optString(
                                        "updatedAt",
                                        activity.optString("createdAt", "")
                                    )

                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(9.dp)
                                    ) {
                                        Box(
                                            Modifier.size(8.dp)
                                                .background(activityAccent, RoundedCornerShape(50))
                                        )
                                        Column(Modifier.weight(1f)) {
                                            Text(
                                                activity.optString("agentId", "Unknown"),
                                                color = Color.White,
                                                fontSize = 10.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Text(
                                                activityStatus.replace("_", " "),
                                                color = activityAccent,
                                                fontSize = 9.sp
                                            )
                                        }
                                        Text(
                                            activityTime.take(16).replace("T", " "),
                                            color = Color(0xFF91AFC1),
                                            fontSize = 8.sp
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(Modifier.height(20.dp))
                        Text(
                            if (english) "RECENT TASKS" else "آخر المهام",
                            color = cyan,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Black
                        )
                        Spacer(Modifier.height(10.dp))
                        if (recentTasks == null || recentTasks.length() == 0) {
                            Text(
                                if (english) "No recent tasks" else "لا توجد مهام حديثة",
                                color = Color.LightGray,
                                fontSize = 11.sp
                            )
                        } else {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                for (i in 0 until minOf(recentTasks.length(), 8)) {
                                    val task = recentTasks.optJSONObject(i) ?: continue
                                    MonitorRecentTaskCard(
                                        agent = task.optString("agentId", "Unknown"),
                                        status = task.optString("status", "UNKNOWN"),
                                        taskId = task.optString("id", ""),
                                        provider = task.optString("provider", ""),
                                        priority = task.optString("priority", ""),
                                        error = task.optString("error", ""),
                                        retryCount = task.optInt("retryCount", 0),
                                        attemptedAgents = task.optJSONArray("attemptedAgents")?.toString().orEmpty(),
                                        attemptedProviders = task.optJSONArray("attemptedProviders")?.toString().orEmpty(),
                                        qualityScore = if (task.has("qualityScore")) task.optDouble("qualityScore").toString() else "",
                                        qualityPassed = if (task.has("qualityPassed")) task.optBoolean("qualityPassed").toString() else "",
                                        createdAt = task.optString("createdAt", ""),
                                        updatedAt = task.optString("updatedAt", ""),
                                        waitingReason = task.optString("waitingReason", ""),
                                        english = english
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
        NovatrixBottomNav(english, "monitor", onNavigate)
    }
}


@Composable
private fun MonitorOrchestrationCard(
    status: String,
    summary: String,
    decision: String,
    reason: String,
    progress: Int,
    delegated: Int,
    completed: Int,
    failed: Int,
    rejected: Int,
    running: Int,
    queued: Int,
    pending: Int,
    report: String,
    decisionAt: String,
    reportAt: String,
    reportError: String,
    tasks: org.json.JSONArray?,
    english: Boolean
) {
    Surface(
        color = Color(0xFF10283D),
        shape = RoundedCornerShape(16.dp),
        border = androidx.compose.foundation.BorderStroke(
            1.dp, Color(0xFF42D7E8).copy(alpha = 0.28f)
        ),
        shadowElevation = 5.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            Modifier.padding(13.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    if (english) "CEO ORCHESTRATION" else "تنسيق المدير التنفيذي",
                    color = Color(0xFF70D9F5),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Black,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    status.replace("_", " "),
                    color = Color(0xFF66D9A5),
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            if (summary.isNotBlank() && summary != "null") {
                Text(summary, color = Color.White, fontSize = 11.sp)
            }

            Text(
                "${if (english) "CEO decision" else "قرار CEO"}: ${decision.ifBlank { "—" }}",
                color = Color(0xFFFFCC80),
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold
            )

            if (reason.isNotBlank() && reason != "null") {
                Text(
                    "${if (english) "Reason" else "السبب"}: $reason",
                    color = Color(0xFFB8CBD8),
                    fontSize = 10.sp
                )
            }

            Text(
                "${if (english) "Progress" else "التقدم"}: ${progress.coerceIn(0, 100)}%",
                color = Color(0xFF70D9F5),
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                "${if (english) "Delegated" else "المفوضة"}: $delegated   |   " +
                    "${if (english) "Completed" else "المكتملة"}: $completed",
                color = Color(0xFFDAE8F0),
                fontSize = 10.sp
            )
            Text(
                "${if (english) "Running" else "الجارية"}: $running   |   " +
                    "${if (english) "Queued" else "المنتظرة"}: $queued   |   " +
                    "${if (english) "Pending approval" else "بانتظار الموافقة"}: $pending",
                color = Color(0xFFB8CBD8),
                fontSize = 10.sp
            )
            Text(
                "${if (english) "Failed" else "الفاشلة"}: $failed   |   " +
                    "${if (english) "Rejected" else "المرفوضة"}: $rejected",
                color = Color(0xFFFF9999),
                fontSize = 10.sp
            )

            if (tasks != null && tasks.length() > 0) {
                Text(
                    if (english) "DELEGATED AGENT TASKS" else "مهام الوكلاء المفوضة",
                    color = Color(0xFF70D9F5),
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Black
                )

                for (taskIndex in 0 until minOf(tasks.length(), 12)) {
                    val task = tasks.optJSONObject(taskIndex) ?: continue
                    val agent = task.optString("agentId", "unknown")
                    val taskStatus = task.optString("status", "UNKNOWN")
                    val taskId = task.optString("id", "")
                    val order = task.optInt("planOrder", 0)
                    val priority = task.optString("priority", "")
                    val retries = task.optInt("retryCount", 0)
                    val dependency = task.opt("dependsOn")?.toString().orEmpty()
                    val waiting = task.optString("waitingReason", "")
                    val agents = task.opt("attemptedAgents")?.toString().orEmpty()
                    val providers = task.opt("attemptedProviders")?.toString().orEmpty()
                    val quality = if (task.has("qualityScore"))
                        task.optDouble("qualityScore").toString() else ""
                    val qualityPassed = if (task.has("qualityPassed"))
                        task.optBoolean("qualityPassed").toString() else ""
                    val error = task.optString("error", "")

                    Surface(
                        color = Color(0xFF0B2034),
                        shape = RoundedCornerShape(12.dp),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp, Color(0xFF42D7E8).copy(alpha = 0.16f)
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            Modifier.padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                "${order + 1}. $agent  •  ${taskStatus.replace("_", " ")}",
                                color = Color(0xFF70D9F5),
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold
                            )
                            if (taskId.isNotBlank()) {
                                Text("ID: $taskId", color = Color(0xFF9CB5C7), fontSize = 9.sp)
                            }
                            Text(
                                "${if (english) "Priority" else "الأولوية"}: $priority  |  " +
                                    "${if (english) "Retries" else "إعادة المحاولة"}: $retries",
                                color = Color(0xFFDAE8F0),
                                fontSize = 9.sp
                            )
                            if (dependency.isNotBlank() && dependency != "null" && dependency != "[]") {
                                Text(
                                    "${if (english) "Depends on" else "يعتمد على"}: $dependency",
                                    color = Color(0xFFB8CBD8),
                                    fontSize = 9.sp
                                )
                            }
                            if (waiting.isNotBlank() && waiting != "null") {
                                Text(
                                    "${if (english) "Waiting" else "سبب الانتظار"}: $waiting",
                                    color = Color(0xFFFFCC80),
                                    fontSize = 9.sp
                                )
                            }
                            if (agents.isNotBlank() && agents != "null" && agents != "[]") {
                                Text("Agents: $agents", color = Color(0xFFB8CBD8), fontSize = 9.sp)
                            }
                            if (providers.isNotBlank() && providers != "null" && providers != "[]") {
                                Text("Providers: $providers", color = Color(0xFFB8CBD8), fontSize = 9.sp)
                            }
                            if (quality.isNotBlank() || qualityPassed.isNotBlank()) {
                                Text(
                                    "Quality: ${quality.ifBlank { "—" }}  |  Passed: ${qualityPassed.ifBlank { "—" }}",
                                    color = Color(0xFF9EDFC6),
                                    fontSize = 9.sp
                                )
                            }
                            if (error.isNotBlank() && error != "null") {
                                Text(
                                    "${if (english) "Error" else "الخطأ"}: $error",
                                    color = Color(0xFFFF9999),
                                    fontSize = 9.sp
                                )
                            }
                        }
                    }
                }
            }

            if (decisionAt.isNotBlank() && decisionAt != "null") {
                Text(
                    "${if (english) "CEO decision time" else "تاريخ قرار CEO"}: $decisionAt",
                    color = Color(0xFFB8CBD8),
                    fontSize = 9.sp
                )
            }

            if (
                (report.isNotBlank() && report != "null") ||
                (reportError.isNotBlank() && reportError != "null")
            ) {
                Surface(
                    color = Color(0xFF091B2A),
                    shape = RoundedCornerShape(11.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            if (english) "CEO FINAL REPORT" else "التقرير النهائي للمدير التنفيذي",
                            color = Color(0xFF70D9F5),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Black
                        )

                        if (reportAt.isNotBlank() && reportAt != "null") {
                            Text(
                                "${if (english) "Generated" else "تاريخ الإنشاء"}: $reportAt",
                                color = Color(0xFF9CB5C7),
                                fontSize = 9.sp
                            )
                        }

                        if (report.isNotBlank() && report != "null") {
                            Text(
                                report,
                                color = Color(0xFFDAE8F0),
                                fontSize = 11.sp
                            )
                        }

                        if (reportError.isNotBlank() && reportError != "null") {
                            Text(
                                "${if (english) "Generation error" else "خطأ إنشاء التقرير"}: $reportError",
                                color = Color(0xFFFF9999),
                                fontSize = 10.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MonitorRecentTaskCard(
    agent: String,
    status: String,
    taskId: String,
    provider: String,
    priority: String,
    error: String,
    retryCount: Int,
    attemptedAgents: String,
    attemptedProviders: String,
    qualityScore: String,
    qualityPassed: String,
    createdAt: String,
    updatedAt: String,
    waitingReason: String,
    english: Boolean
) {
    val accent = when (status.uppercase()) {
        "COMPLETED" -> Color(0xFF66D9A5)
        "RUNNING" -> Color(0xFF4CC9F0)
        "FAILED", "REJECTED" -> Color(0xFFFF7777)
        "PENDING_APPROVAL" -> Color(0xFFFFB74D)
        else -> Color(0xFF9AB8C8)
    }

    Surface(
        color = Color(0xFF10283D),
        shape = RoundedCornerShape(15.dp),
        border = androidx.compose.foundation.BorderStroke(
            1.dp, accent.copy(alpha = 0.32f)
        ),
        shadowElevation = 4.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(7.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    agent,
                    color = Color.White,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    status.replace("_", " "),
                    color = accent,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Black
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                Text(
                    "${if (english) "Provider" else "المزوّد"}: ${provider.ifBlank { "—" }}",
                    color = Color(0xFF91CDE5),
                    fontSize = 10.sp
                )
                Text(
                    "${if (english) "Priority" else "الأولوية"}: ${priority.ifBlank { "—" }}",
                    color = Color(0xFFFFCC80),
                    fontSize = 10.sp
                )
            }

            Text(
                "${if (english) "Retry attempts" else "محاولات الإعادة"}: $retryCount",
                color = Color(0xFFFFCC80),
                fontSize = 10.sp
            )

            if (createdAt.isNotBlank() || updatedAt.isNotBlank()) {
                Column(
                    modifier = Modifier.fillMaxWidth()
                        .background(Color(0xFF0B2034), RoundedCornerShape(11.dp))
                        .border(
                            1.dp,
                            Color(0xFF42D7E8).copy(alpha = 0.16f),
                            RoundedCornerShape(11.dp)
                        )
                        .padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(7.dp)
                ) {
                    Text(
                        if (english) "EXECUTION HISTORY" else "سجل تنفيذ المهمة",
                        color = Color(0xFF42D7E8),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )

                    if (createdAt.isNotBlank()) Text(
                        "●  ${if (english) "Task created" else "تم إنشاء المهمة"}: ${createdAt.take(19).replace("T", " ")}",
                        color = Color(0xFF91CDE5),
                        fontSize = 9.sp
                    )

                    Text(
                        "●  ${if (english) "Execution attempts" else "محاولات التنفيذ"}: $retryCount",
                        color = Color(0xFFFFCC80),
                        fontSize = 9.sp
                    )

                    if (updatedAt.isNotBlank()) Text(
                        "●  ${if (english) "Last update" else "آخر تحديث"}: ${updatedAt.take(19).replace("T", " ")}",
                        color = accent,
                        fontSize = 9.sp
                    )

                    Text(
                        "●  ${if (english) "Current status" else "الحالة الحالية"}: ${status.replace("_", " ")}",
                        color = accent,
                        fontSize = 9.sp
                    )
                }
            }

            if (attemptedAgents.isNotBlank() && attemptedAgents != "null" && attemptedAgents != "[]") {
                Text(
                    "${if (english) "Tried agents" else "الوكلاء المجربون"}: $attemptedAgents",
                    color = Color(0xFFB8CBD8),
                    fontSize = 9.sp
                )
            }

            if (attemptedProviders.isNotBlank() && attemptedProviders != "null" && attemptedProviders != "[]") {
                Text(
                    "${if (english) "Tried providers" else "المزوّدون المجربون"}: $attemptedProviders",
                    color = Color(0xFFB8CBD8),
                    fontSize = 9.sp
                )
            }

            if (qualityScore.isNotBlank() || qualityPassed.isNotBlank()) {
                Text(
                    "Quality: ${qualityScore.ifBlank { "—" }}  |  Passed: ${qualityPassed.ifBlank { "—" }}",
                    color = Color(0xFF9EDFC6),
                    fontSize = 9.sp
                )
            }

            if (waitingReason.isNotBlank() && waitingReason != "null") {
                Text(
                    "${if (english) "Waiting reason" else "سبب الانتظار"}: $waitingReason",
                    color = Color(0xFFFFCC80),
                    fontSize = 10.sp
                )
            }

            if (error.isNotBlank() && error != "null") {
                Text(
                    "${if (english) "Error" else "الخطأ"}: $error",
                    color = Color(0xFFFF8888),
                    fontSize = 10.sp
                )
            }

            if (taskId.isNotBlank()) {
                Text(
                    "ID: $taskId",
                    color = Color(0xFF91AFC1),
                    fontSize = 9.sp
                )
            }
        }
    }
}

@Composable
private fun MonitorStatusRow(
    label: String,
    count: Int,
    accent: Color
) {
    Row(
        modifier = Modifier.fillMaxWidth()
            .background(Color(0xFF10283D), RoundedCornerShape(12.dp))
            .border(
                1.dp,
                accent.copy(alpha = 0.28f),
                RoundedCornerShape(12.dp)
            )
            .padding(horizontal = 13.dp, vertical = 11.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier.size(8.dp).background(accent, RoundedCornerShape(50))
        )
        Spacer(Modifier.width(10.dp))
        Text(
            label,
            color = Color(0xFFD6E5EF),
            fontSize = 11.sp,
            modifier = Modifier.weight(1f)
        )
        Text(
            count.toString(),
            color = accent,
            fontSize = 14.sp,
            fontWeight = FontWeight.Black
        )
    }
}

@Composable
private fun MonitorMetricCard(
    label: String,
    value: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        color = Color(0xFF10283D),
        shape = RoundedCornerShape(15.dp),
        border = androidx.compose.foundation.BorderStroke(
            1.dp, accent.copy(alpha = 0.32f)
        ),
        shadowElevation = 4.dp,
        modifier = modifier.height(90.dp)
    ) {
        Column(
            Modifier.padding(12.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                label,
                color = Color(0xFFAAC4D5),
                fontSize = 9.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                value,
                color = accent,
                fontSize = 24.sp,
                fontWeight = FontWeight.Black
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



private data class NovatrixTask(
    val id: String,
    val agentId: String,
    val message: String,
    val status: String,
    val result: String? = null,
    val error: String? = null,
    val approvalRequired: Boolean = false,
    val parentTaskId: String? = null
)

private data class NovatrixProvider(
    val id: String,
    val configured: Boolean,
    val model: String
)

private data class NovatrixAuditEntry(
    val taskId: String,
    val action: String,
    val timestamp: String,
    val details: String? = null
)

private suspend fun loadNovatrixAudit(): List<NovatrixAuditEntry> =
    withContext(Dispatchers.IO) {
        val connection = URL("http://127.0.0.1:3000/api/audit")
            .openConnection() as HttpURLConnection
        try {
            connection.requestMethod = "GET"
            connection.connectTimeout = 10000
            connection.readTimeout = 20000

            val status = connection.responseCode
            val stream = if (status in 200..299) {
                connection.inputStream
            } else {
                connection.errorStream
            }
            val response = stream?.bufferedReader()?.use { it.readText() }.orEmpty()

            if (status !in 200..299) {
                throw IOException("Audit server error $status: $response")
            }

            val array = JSONObject(response).optJSONArray("entries")
                ?: return@withContext emptyList()

            (0 until array.length()).mapNotNull { index ->
                val item = array.optJSONObject(index) ?: return@mapNotNull null
                NovatrixAuditEntry(
                    taskId = item.optString("taskId"),
                    action = item.optString("action", "UNKNOWN"),
                    timestamp = item.optString("timestamp"),
                    details = item.optString("details").takeIf { it.isNotBlank() }
                )
            }
        } finally {
            connection.disconnect()
        }
    }


private suspend fun loadNovatrixMonitoring(): JSONObject =
    withContext(Dispatchers.IO) {
        val connection = URL("http://127.0.0.1:3000/api/monitoring")
            .openConnection() as HttpURLConnection

        try {
            connection.requestMethod = "GET"
            connection.connectTimeout = 10000
            connection.readTimeout = 20000

            val status = connection.responseCode
            val stream = if (status in 200..299) {
                connection.inputStream
            } else {
                connection.errorStream
            }

            val response = stream?.bufferedReader()?.use { it.readText() }.orEmpty()

            if (status !in 200..299) {
                throw IOException("Monitoring server error $status: $response")
            }

            val json = try {
                JSONObject(response)
            } catch (_: Exception) {
                throw IOException("Invalid monitoring response from server")
            }

            if (!json.has("dashboard")) {
                throw IOException("Monitoring dashboard data missing")
            }

            json
        } finally {
            connection.disconnect()
        }
    }

private suspend fun submitNovatrixTaskDecision(
    taskId: String,
    approve: Boolean,
    ownerToken: String
) = withContext(Dispatchers.IO) {
    if (ownerToken.isBlank()) throw IOException("Owner approval token is required")

    val action = if (approve) "approve" else "reject"
    val connection = URL("http://127.0.0.1:3000/api/tasks/$taskId/$action")
        .openConnection() as HttpURLConnection

    try {
        connection.requestMethod = "POST"
        connection.connectTimeout = 10000
        connection.readTimeout = if (approve) 300000 else 20000
        connection.setRequestProperty("x-owner-approval-token", ownerToken)

        val status = connection.responseCode
        val stream = if (status in 200..299) connection.inputStream
            else connection.errorStream
        val response = stream?.bufferedReader()?.use { it.readText() }.orEmpty()

        if (status !in 200..299) {
            val detail = try {
                JSONObject(response).optString("error", "Server error $status")
            } catch (_: Exception) {
                "Server error $status"
            }
            throw IOException(detail)
        }
    } finally {
        connection.disconnect()
    }
}

private suspend fun loadNovatrixTasks(): List<NovatrixTask> =
    withContext(Dispatchers.IO) {
        val connection = URL("http://127.0.0.1:3000/api/tasks")
            .openConnection() as HttpURLConnection
        try {
            connection.requestMethod = "GET"
            connection.connectTimeout = 10000
            connection.readTimeout = 20000

            val status = connection.responseCode
            val stream = if (status in 200..299) {
                connection.inputStream
            } else {
                connection.errorStream
            }
            val response = stream?.bufferedReader()?.use { it.readText() }.orEmpty()

            if (status !in 200..299) {
                throw IOException("Server error $status: $response")
            }

            val array = JSONObject(response).optJSONArray("tasks")
                ?: return@withContext emptyList()

            (0 until array.length()).mapNotNull { index ->
                val item = array.optJSONObject(index) ?: return@mapNotNull null
                NovatrixTask(
                    id = item.optString("id"),
                    agentId = item.optString("agentId"),
                    message = item.optString("message"),
                    status = item.optString("status", "UNKNOWN"),
                    result = item.optString("result").takeIf { it.isNotBlank() },
                    error = item.optString("error").takeIf { it.isNotBlank() },
                    approvalRequired = item.optBoolean("approvalRequired", false),
                    parentTaskId = item.optString("parentTaskId").takeIf { it.isNotBlank() && it != "null" }
                )
            }
        } finally {
            connection.disconnect()
        }
    }

private suspend fun loadNovatrixAgentWorkspace(agentId: String): List<NovatrixTask> =
    withContext(Dispatchers.IO) {
        val connection = URL("http://127.0.0.1:3000/api/agents/$agentId/workspace")
            .openConnection() as HttpURLConnection
        try {
            connection.requestMethod = "GET"
            connection.connectTimeout = 10000
            connection.readTimeout = 20000

            val status = connection.responseCode
            val stream = if (status in 200..299) connection.inputStream
                else connection.errorStream
            val response = stream?.bufferedReader()?.use { it.readText() }.orEmpty()

            if (status !in 200..299) {
                throw IOException("Workspace server error $status: $response")
            }

            val array = JSONObject(response).optJSONArray("tasks")
                ?: return@withContext emptyList()

            (0 until array.length()).mapNotNull { index ->
                val item = array.optJSONObject(index) ?: return@mapNotNull null
                NovatrixTask(
                    id = item.optString("id"),
                    agentId = item.optString("agentId"),
                    message = item.optString("message"),
                    status = item.optString("status", "UNKNOWN"),
                    result = item.optString("result").takeIf { it.isNotBlank() },
                    error = item.optString("error").takeIf { it.isNotBlank() },
                    approvalRequired = item.optBoolean("approvalRequired", false),
                    parentTaskId = item.optString("parentTaskId").takeIf { it.isNotBlank() && it != "null" }
                )
            }
        } finally {
            connection.disconnect()
        }
    }

private suspend fun loadNovatrixProviders(): List<NovatrixProvider> =
    withContext(Dispatchers.IO) {
        val connection = URL("http://127.0.0.1:3000/api/providers")
            .openConnection() as HttpURLConnection
        try {
            connection.requestMethod = "GET"
            connection.connectTimeout = 10000
            connection.readTimeout = 15000

            val status = connection.responseCode
            if (status !in 200..299) {
                throw IOException("Provider status error: $status")
            }

            val response = connection.inputStream.bufferedReader().use { it.readText() }
            val providers = JSONObject(response).optJSONObject("providers")
                ?: throw IOException("Provider data missing")

            listOf("gemini", "openai", "openrouter").map { id ->
                val item = providers.optJSONObject(id) ?: JSONObject()
                NovatrixProvider(
                    id = id,
                    configured = item.optBoolean("configured", false),
                    model = item.optString("model", "unknown")
                )
            }
        } finally {
            connection.disconnect()
        }
    }

private suspend fun submitNovatrixOrchestration(message: String): JSONObject =
    withContext(Dispatchers.IO) {
        val connection = URL("http://127.0.0.1:3000/api/ceo/orchestrate")
            .openConnection() as HttpURLConnection
        try {
            connection.requestMethod = "POST"
            connection.connectTimeout = 15000
            connection.readTimeout = 300000
            connection.doOutput = true
            connection.setRequestProperty("Content-Type", "application/json; charset=utf-8")

            val payload = JSONObject()
                .put("message", message)
                .put("provider", "gemini")
                .toString()

            connection.outputStream.use {
                it.write(payload.toByteArray(Charsets.UTF_8))
            }

            val status = connection.responseCode
            val stream = if (status in 200..299) connection.inputStream else connection.errorStream
            val response = stream?.bufferedReader()?.use { it.readText() }.orEmpty()
            val json = try {
                JSONObject(response)
            } catch (_: Exception) {
                throw IOException("Invalid CEO response from server")
            }

            if (status !in 200..299) {
                throw IOException(json.optString("error", "CEO server error $status"))
            }
            json
        } finally {
            connection.disconnect()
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
    else -> throw IllegalArgumentException("Unknown agent: $name")
}

private suspend fun submitNovatrixTask(
    agentId: String,
    message: String
): NovatrixTask = withContext(Dispatchers.IO) {
    val connection = URL("http://127.0.0.1:3000/api/tasks")
        .openConnection() as HttpURLConnection

    try {
        connection.requestMethod = "POST"
        connection.connectTimeout = 15000
        connection.readTimeout = 120000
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

        val statusCode = connection.responseCode
        val stream = if (statusCode in 200..299) {
            connection.inputStream
        } else {
            connection.errorStream
        }

        val response = stream?.bufferedReader()?.use { it.readText() }.orEmpty()

        if (statusCode !in 200..299) {
            val errorMessage = try {
                JSONObject(response).optString("error", response)
            } catch (_: Exception) {
                response
            }
            throw IOException("Server error $statusCode: $errorMessage")
        }

        val taskJson = JSONObject(response).optJSONObject("task")
            ?: throw IOException("Server response did not contain a task")

        NovatrixTask(
            id = taskJson.optString("id"),
            agentId = taskJson.optString("agentId"),
            message = taskJson.optString("message"),
            status = taskJson.optString("status", "UNKNOWN"),
            result = taskJson.optString("result").takeIf { it.isNotBlank() },
            error = taskJson.optString("error").takeIf { it.isNotBlank() },
            approvalRequired = taskJson.optBoolean("approvalRequired", false)
        )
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
    var taskStatus by remember(agent.name) { mutableStateOf("") }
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
            Modifier.fillMaxWidth()
                .verticalScroll(androidx.compose.foundation.rememberScrollState())
                .padding(18.dp)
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
                        taskStatus = ""
                        taskInput = message

                        scope.launch {
                            try {
                                val submittedTask = submitNovatrixTask(
                                    getAgentId(agent.name),
                                    message
                                )

                                taskStatus = submittedTask.status
                                answer = submittedTask.result.orEmpty()

                                if (submittedTask.status == "FAILED") {
                                    error = submittedTask.error ?: "Task execution failed"
                                }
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
                        loading -> if (english) "CONNECTING TO NOVATRIX..."
                                    else "جاري إرسال المهمة إلى NOVATRIX..."
                        english -> "SUBMIT TASK"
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

            if (taskStatus.isNotBlank()) {
                Spacer(Modifier.height(12.dp))
                Text(
                    if (english) "TASK STATUS: $taskStatus"
                    else "حالة المهمة: $taskStatus",
                    color = when (taskStatus) {
                        "COMPLETED" -> Color(0xFF62D99A)
                        "PENDING_APPROVAL" -> Color(0xFFFFC857)
                        "FAILED", "REJECTED" -> Color(0xFFFF7777)
                        else -> cyan
                    },
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp
                )

                if (taskStatus == "PENDING_APPROVAL") {
                    Text(
                        if (english) "Waiting for owner approval before execution."
                        else "المهمة تنتظر موافقة المالك قبل التنفيذ.",
                        color = Color(0xFFFFC857),
                        fontSize = 12.sp
                    )
                }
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
