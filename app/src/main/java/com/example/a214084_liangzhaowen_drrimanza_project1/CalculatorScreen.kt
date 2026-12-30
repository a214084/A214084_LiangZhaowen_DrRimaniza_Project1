package com.example.a214084_liangzhaowen_drrimanza_project1
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlin.math.roundToInt

@Composable
fun CalculatorScreen(navController: NavController, viewModel: AppViewModel) {
    var weight by remember { mutableStateOf(viewModel.appState.userWeight.toFloat()) }
    var exercise by remember { mutableStateOf(viewModel.appState.exerciseMins.toFloat()) }

    val calculatedGoal = (weight * 35 + exercise * 15).roundToInt()

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Science Goal Calculator", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(40.dp))

        Text("Weight: ${weight.roundToInt()} kg", fontSize = 18.sp)
        Slider(
            value = weight,
            onValueChange = { weight = it },
            valueRange = 40f..120f
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text("Exercise: ${exercise.roundToInt()} mins", fontSize = 18.sp)
        Slider(
            value = exercise,
            onValueChange = { exercise = it },
            valueRange = 0f..120f
        )

        Spacer(modifier = Modifier.height(40.dp))

        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Your Daily Goal", fontSize = 16.sp)
                Text("$calculatedGoal ml", fontSize = 36.sp, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        //  将计算结果保存到共享 ViewModel
        Button(
            onClick = {
                viewModel.calculateAndSetGoal(weight.roundToInt(), exercise.roundToInt())
                navController.popBackStack()
            },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(16.dp)
        ) { Text("Apply Goal", fontSize = 18.sp) }
    }
}