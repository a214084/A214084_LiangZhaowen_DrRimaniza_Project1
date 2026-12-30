package com.example.a214084_liangzhaowen_drrimanza_project1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.a214084_liangzhaowen_drrimanza_project1.ui.theme.AquaTrackTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AquaTrackTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {

                    //  Navigation 控制器
                    val navController = rememberNavController()

                    //  实例化唯一的 ViewModel
                    // 在 NavHost 外部创建，确保接下来定义的 5 个屏幕使用的是同一个 ViewModel 实例。
                    val sharedViewModel: AppViewModel = viewModel()

                    //  NavHost (至少 5 个屏幕)
                    NavHost(navController = navController, startDestination = "home") {
                        composable("home") { HomeScreen(navController, sharedViewModel) }
                        composable("add_log") { AddLogScreen(navController, sharedViewModel) }
                        composable("calculator") { CalculatorScreen(navController, sharedViewModel) }
                        composable("history") { HistoryScreen(navController, sharedViewModel) }
                        composable("profile") { ProfileScreen(navController, sharedViewModel) }
                    }
                }
            }
        }
    }
}