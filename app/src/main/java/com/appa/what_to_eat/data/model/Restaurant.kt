package com.appa.what_to_eat.data.model

data class Restaurant(
    val id: Int,
    val name: String,
    val rating: Float, // 评分 4.5
    val type: String,  // 火锅、烧烤
    val imageUrl: String
)