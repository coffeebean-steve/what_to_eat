package com.appa.what_to_eat.ui.home

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.appa.what_to_eat.R
import com.appa.what_to_eat.databinding.FragmentHomeBinding

class HomeFragment : Fragment(R.layout.fragment_home) {

    // 1. 获取 ViewModel
    private val viewModel: HomeViewModel by viewModels()

    // 2. ViewBinding 变量
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentHomeBinding.bind(view)

        // 初始化 RecyclerView Adapter
        val adapter = RestaurantAdapter()
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter

        // --- 核心：观察 ViewModel 的数据变化 ---

        // 观察数据列表
        viewModel.restaurantList.observe(viewLifecycleOwner) { list ->
            // 当数据变化时，自动更新列表
            adapter.submitList(list)
        }

        // 观察加载状态
        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}