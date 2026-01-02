package com.appa.what_to_eat.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.appa.what_to_eat.data.model.Restaurant
import com.appa.what_to_eat.data.repository.MainRepository
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {

    private val repository = MainRepository()

    // 1. 餐厅列表数据 (UI 观察这个)
    private val _restaurantList = MutableLiveData<List<Restaurant>>()
    val restaurantList: LiveData<List<Restaurant>> = _restaurantList

    // 2. 加载状态 (UI 观察这个来显示/隐藏进度条)
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    // 初始化时就获取一次数据
    init {
        fetchData()
    }

    fun fetchData() {
        // 开启协程 (在后台线程工作)
        viewModelScope.launch {
            try {
                _isLoading.value = true // 开始加载
                val data = repository.getRecommendRestaurants()
                _restaurantList.value = data // 数据回来了，更新 LiveData
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _isLoading.value = false // 结束加载
            }
        }
    }
}