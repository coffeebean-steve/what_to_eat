package com.appa.what_to_eat.ui.home

class HomeFragment : Fragment(R.layout.fragment_home) {

    // 使用 'by viewModels()' 懒加载 VM，需要 activity-ktx 库
    private val viewModel: HomeViewModel by viewModels()

    // ViewBinding (需要在build.gradle开启)
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentHomeBinding.bind(view)

        // 1. 观察数据变化
        viewModel.restaurantList.observe(viewLifecycleOwner) { list ->
            // 数据回来了，更新 RecyclerView
            // adapter.submitList(list)
            Log.d("HomeFragment", "收到数据: ${list.size} 条")
        }

        viewModel.isLoading.observe(viewLifecycleOwner) { loading ->
            // 控制进度条显示/隐藏
            binding.progressBar.visibility = if (loading) View.VISIBLE else View.GONE
        }

        // 2. 发起请求
        viewModel.fetchRestaurants()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}