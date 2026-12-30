package com.example.a214084_liangzhaowen_drrimanza_project1

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

//  ViewModel (共享数据)
// 作用：跨 5 个屏幕共享状态，且旋转屏幕不丢失数据。
class AppViewModel : ViewModel() {
    // 使用 mutableStateOf 包裹 AppState，数据一变，UI 自动重组。
    var appState by mutableStateOf(AppState())
        private set

    //  Add Item (添加数据)
    // 用户在 AddLogScreen 点击保存时调用此方法，将新数据加入 List。
    fun addLog(amount: Int, type: String, quality: String = "Good") {
        if (amount <= 0) return
        val newLog = WaterLog((appState.logs.maxOfOrNull { it.id } ?: 0) + 1, amount, type, quality)

        // 使用 copy() 创建新实例，触发 Compose 的 Recomposition (界面刷新)
        appState = appState.copy(logs = appState.logs + newLog)
    }

    //  科学计算 (Calculation / Processing)
    // 根据用户输入的体重和运动时间，计算科学的目标饮水量。
    fun calculateAndSetGoal(weight: Int, exerciseMins: Int) {
        val newGoal = (weight * 35) + (exerciseMins * 15)
        appState = appState.copy(userWeight = weight, exerciseMins = exerciseMins, dailyGoal = newGoal)
    }

    fun resetData() {
        appState = AppState()
    }
}