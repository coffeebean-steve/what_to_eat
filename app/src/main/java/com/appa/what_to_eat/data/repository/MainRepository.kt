package com.appa.what_to_eat.data.repository

class MainRepository {
    // 这里调用网络接口
    suspend fun getRestaurants(): List<Restaurant> {
        // 模拟数据，实际应调用 RetrofitClient.api.getRecommendRestaurants()
        // 为了防Crash和方便测试，先返回假数据
        return listOf(
            Restaurant(1, "海底捞火锅", 4.9f, "火锅", "https://example.com/1.jpg"),
            Restaurant(2, "麦当劳", 4.5f, "快餐", "https://example.com/2.jpg"),
            Restaurant(3, "沙县小吃", 5.0f, "中餐", "https://example.com/3.jpg")
        )
    }
}