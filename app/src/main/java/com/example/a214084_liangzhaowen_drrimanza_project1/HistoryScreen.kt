package com.example.a214084_liangzhaowen_drrimanza_project1

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun HistoryScreen(navController: NavController, viewModel: AppViewModel) {
    Column(modifier = Modifier.fillMaxSize().padding(20.dp)) {
        Text("History Logs", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))

        //  显示跨屏幕添加的 Item
        // 检查 ViewModel 里的列表是否为空，展示不同的 UI。
        if (viewModel.appState.logs.isEmpty()) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("💧", fontSize = 64.sp)
                Text("No logs yet.", color = Color.Gray, fontSize = 18.sp)
            }
        } else {
            // 使用 LazyColumn 渲染列表项
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(viewModel.appState.logs) { log ->
                    val isIntake = log.type == "Intake"
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isIntake) Color(0xFFE3F2FD) else Color(0xFFE8F5E9)
                        )
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = if (isIntake) "💧 Drank Water" else "🌱 Saved Water",
                                fontSize = 16.sp,
                                color = if (isIntake) Color(0xFF1565C0) else Color(0xFF2E7D32)
                            )
                            Text("${log.amount} ml", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        }
                    }
                }
            }
        }
        Spacer(modifier = Modifier.weight(1f))
        Button(onClick = { navController.popBackStack() }, modifier = Modifier.fillMaxWidth().height(50.dp), shape = RoundedCornerShape(12.dp)) { Text("Back") }
    }
}