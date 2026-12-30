package com.example.a214084_liangzhaowen_drrimanza_project1

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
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
fun HomeScreen(navController: NavController, viewModel: AppViewModel) {
    //  读取共享状态
    // 从 ViewModel 获取当前数据。这里的数据改变，UI 会自动刷新。
    val intake = viewModel.appState.totalIntake
    val saved = viewModel.appState.totalSaved
    val goal = viewModel.appState.dailyGoal
    val progress = if (goal > 0) (intake.toFloat() / goal.toFloat()).coerceIn(0f, 1f) else 0f

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 顶部栏
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 30.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("AquaTrack", fontSize = 28.sp, fontWeight = FontWeight.ExtraBold, color = MaterialTheme.colorScheme.primary)
                Text("SDG 6 - A214084", fontSize = 14.sp, color = Color.Gray)
            }
            IconButton(onClick = { navController.navigate("profile") }) {
                Icon(Icons.Default.Settings, contentDescription = "Profile", tint = Color.Gray)
            }
        }

        // 动态圆环进度条
        Box(contentAlignment = Alignment.Center) {
            CircularProgressIndicator(
                progress = { progress }, // 自动计算百分比并画出圆环
                modifier = Modifier.size(220.dp),
                color = MaterialTheme.colorScheme.primary,
                strokeWidth = 16.dp,
                trackColor = MaterialTheme.colorScheme.primaryContainer
            )
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("$intake", fontSize = 56.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                Text("/ $goal ml", fontSize = 16.sp, color = Color.Gray, fontWeight = FontWeight.Medium)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // 节水量卡片
        ElevatedCard(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.elevatedCardColors(containerColor = Color(0xFFE8F5E9))
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Star, contentDescription = "Saved", tint = Color(0xFF2E7D32))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Water Saved: ", fontSize = 16.sp, color = Color(0xFF2E7D32))
                Text("$saved ml", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2E7D32))
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        //  点击跳转到 Form Input 屏幕
        Button(
            onClick = { navController.navigate("add_log") },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Icon(Icons.Default.Add, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Add New Log", fontSize = 18.sp)
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedButton(
                onClick = { navController.navigate("calculator") },
                modifier = Modifier.weight(1f).height(50.dp),
                shape = RoundedCornerShape(16.dp)
            ) { Text("Calculate Goal") }

            OutlinedButton(
                onClick = { navController.navigate("history") },
                modifier = Modifier.weight(1f).height(50.dp),
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(Icons.Default.List, contentDescription = null)
                Spacer(modifier = Modifier.width(4.dp))
                Text("History")
            }
        }
    }
}