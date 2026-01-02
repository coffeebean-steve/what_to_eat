package com.appa.what_to_eat.data.repository

import com.appa.what_to_eat.data.model.Restaurant
import kotlinx.coroutines.delay

class MainRepository {

    // suspend 挂起函数，模拟耗时的网络请求
    suspend fun getRecommendRestaurants(): List<Restaurant> {
        // 模拟网络延迟 1.5秒，这样你可以看到加载转圈的效果
        delay(1500)

        // 返回模拟数据
        return listOf(
            Restaurant(1, "海底捞火锅", 4.9f, "火锅", "¥120/人", "https://img.meituan.net/msmerchant/054b5de0ba035097816932a3006932454522923.jpg"),
            Restaurant(2, "疯狂星期四肯德基", 4.5f, "快餐", "¥39/人", "https://img.meituan.net/msmerchant/6a62024227d81a89c36219159336109f183786.jpg"),
            Restaurant(3, "东北烧烤王", 4.7f, "烧烤", "¥60/人", "https://img.meituan.net/msmerchant/4e405a46876c43336208a0e882208034547966.jpg"),
            Restaurant(4, "绝味鸭脖", 4.2f, "小吃", "¥25/人", "https://img.meituan.net/msmerchant/2202685934145c225381395995876359239591.jpg"),
            Restaurant(5, "沙县小吃", 5.0f, "中餐", "¥15/人", "https://img.meituan.net/msmerchant/f1b806d209425176214247672224520935398.jpg")
        )
    }
}