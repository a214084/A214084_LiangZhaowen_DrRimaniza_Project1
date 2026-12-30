package com.example.a214084_liangzhaowen_drrimanza_project1

//  Data Class
// 作用：定义 App 的基础数据结构。包含打卡记录和 App 的全局状态。
data class WaterLog(
    val id: Int,
    val amount: Int,
    val type: String, // "Intake" (喝水) 或 "Saved" (节水)
    val quality: String = "Good"
)

data class AppState(
    val logs: List<WaterLog> = emptyList(), //  存储所有用户添加的 Item
    val userWeight: Int = 60,
    val exerciseMins: Int = 30,
    val dailyGoal: Int = 2400
) {
    // 动态计算属性 (Calculation)
    // 每次 logs 列表发生变化时，这些值会自动重新计算，驱动 UI 更新。
    val totalIntake: Int get() = logs.filter { it.type == "Intake" }.sumOf { it.amount }
    val totalSaved: Int get() = logs.filter { it.type == "Saved" }.sumOf { it.amount }

    //  成就解锁逻辑：当喝水量达标时，自动变为 true。
    val isHydrationGoalMet: Boolean get() = totalIntake >= dailyGoal
    val isEcoWarrior: Boolean get() = totalSaved >= 5000
}