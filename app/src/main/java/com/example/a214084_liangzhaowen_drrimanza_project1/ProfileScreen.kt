package com.example.a214084_liangzhaowen_drrimanza_project1

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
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
fun ProfileScreen(navController: NavController, viewModel: AppViewModel) {
    val state = viewModel.appState

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(20.dp))
        Box(modifier = Modifier.size(100.dp).background(MaterialTheme.colorScheme.primary, CircleShape), contentAlignment = Alignment.Center) {
            Text("AR", fontSize = 36.sp, fontWeight = FontWeight.Bold, color = Color.White)
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text("Liang Zhaowen", fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Text("Matric: A214084", fontSize = 14.sp, color = Color.Gray)

        Spacer(modifier = Modifier.height(30.dp))

        //  动态成就徽章
        // 根据 ViewModel 的计算结果（是否达标），自动点亮徽章。
        Text("Achievements", fontSize = 20.sp, fontWeight = FontWeight.Bold, modifier = Modifier.align(Alignment.Start))
        Spacer(modifier = Modifier.height(12.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            AchievementBadge("Hydration", "Master", state.isHydrationGoalMet, Modifier.weight(1f))
            AchievementBadge("Eco", "Warrior", state.isEcoWarrior, Modifier.weight(1f))
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = { viewModel.resetData() },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
            modifier = Modifier.fillMaxWidth().height(50.dp),
            shape = RoundedCornerShape(12.dp)
        ) { Text("Reset All Data") }

        Spacer(modifier = Modifier.height(12.dp))
        OutlinedButton(onClick = { navController.popBackStack() }, modifier = Modifier.fillMaxWidth().height(50.dp), shape = RoundedCornerShape(12.dp)) { Text("Back") }
    }
}

@Composable
fun AchievementBadge(title: String, subtitle: String, isUnlocked: Boolean, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = if (isUnlocked) MaterialTheme.colorScheme.primaryContainer else Color.LightGray.copy(alpha = 0.3f)
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(if (isUnlocked) "🏆" else "🔒", fontSize = 24.sp)
            Text(title, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = if (isUnlocked) MaterialTheme.colorScheme.onPrimaryContainer else Color.Gray)
            Text(subtitle, fontSize = 12.sp, color = Color.Gray)
        }
    }
}