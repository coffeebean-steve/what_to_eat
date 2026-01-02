package com.appa.what_to_eat.data.network

import retrofit2.http.GET
// 👇👇👇 重点是下面这行，引入了 Restaurant 类
import com.appa.what_to_eat.data.model.Restaurant

interface ApiService {
    // 模拟获取推荐餐厅列表
    @GET("v3/b5c7f8d6-3e4a-4b9b-8e1c-xxxxxxxx")
    suspend fun getRecommendRestaurants(): List<Restaurant>
}

// 单例模式创建 Retrofit 实例
object RetrofitClient {
    private const val BASE_URL = "https://run.mocky.io/"

    val api: ApiService by lazy {
        retrofit2.Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}