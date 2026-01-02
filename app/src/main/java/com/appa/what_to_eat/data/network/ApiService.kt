package com.appa.what_to_eat.data.network

import retrofit2.http.GET

interface ApiService {
    // 模拟获取推荐餐厅列表
    // 实际开发中，如果暂时没有后端，我们可以读取本地JSON，或者用mocky.io生成的链接
    @GET("v3/b5c7f8d6-3e4a-4b9b-8e1c-xxxxxxxx") // 示例URL
    suspend fun getRecommendRestaurants(): List<Restaurant>
}

// 单例模式创建 Retrofit 实例 (简单写法)
object RetrofitClient {
    private const val BASE_URL = "https://run.mocky.io/" // 示例域名

    val api: ApiService by lazy {
        retrofit2.Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}