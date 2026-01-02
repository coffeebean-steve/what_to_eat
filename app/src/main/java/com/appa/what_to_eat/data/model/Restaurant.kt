package com.appa.what_to_eat.data.model

// 数据类：定义餐厅的基本信息
data class Restaurant(
    val id: Int,
    val name: String,
    val rating: Float, // 评分，如 4.8
    val type: String,  // 类型，如 "火锅"
    val price: String, // 价格，如 "¥88/人"
    val imageUrl: String // 图片链接
)