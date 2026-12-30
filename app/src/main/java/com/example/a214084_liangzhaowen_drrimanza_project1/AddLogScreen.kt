package com.example.a214084_liangzhaowen_drrimanza_project1

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun AddLogScreen(navController: NavController, viewModel: AppViewModel) {
    var amountText by remember { mutableStateOf("") }
    var isSaved by remember { mutableStateOf(false) }
    val quickAmounts = listOf(200, 300, 500)

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Log Water", style = MaterialTheme.typography.headlineMedium, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold)
        Spacer(modifier = Modifier.height(24.dp))

        // 切换：喝水还是节水
        SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
            SegmentedButton(
                selected = !isSaved,
                onClick = { isSaved = false },
                shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2)
            ) { Text("💧 Drank Water") }
            SegmentedButton(
                selected = isSaved,
                onClick = { isSaved = true },
                shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2)
            ) { Text("🌱 Saved Water") }
        }

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = amountText,
            onValueChange = { amountText = it },
            label = { Text("Amount (ml)") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // 快捷选择
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            quickAmounts.forEach { amount ->
                AssistChip(
                    onClick = { amountText = amount.toString() },
                    label = { Text("+$amount ml") }
                )
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        //  添加 Item 到 ViewModel
        Button(
            onClick = {
                val amt = amountText.toIntOrNull() ?: 0
                viewModel.addLog(amt, if (isSaved) "Saved" else "Intake") // 调 ViewModel 存数据
                navController.popBackStack() // 返回主页
            },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(16.dp)
        ) { Text("Save Record", fontSize = 18.sp) }
    }
}