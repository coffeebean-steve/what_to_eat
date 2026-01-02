package com.appa.what_to_eat.ui.home

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {

    private val repository = MainRepository()

    // LiveData 用于通知 UI 更新
    val restaurantList = MutableLiveData<List<Restaurant>>()
    val isLoading = MutableLiveData<Boolean>()

    fun fetchRestaurants() {
        isLoading.value = true
        // 启动协程，不阻塞主线程
        viewModelScope.launch {
            try {
                // 模拟网络延迟
                kotlinx.coroutines.delay(1000)
                val data = repository.getRestaurants()
                restaurantList.value = data
            } catch (e: Exception) {
                // 处理错误
            } finally {
                isLoading.value = false
            }
        }
    }
}