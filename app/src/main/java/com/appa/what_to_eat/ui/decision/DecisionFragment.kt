package com.appa.what_to_eat.ui.decision

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.appa.what_to_eat.R
import com.appa.what_to_eat.databinding.FragmentDecisionBinding

class DecisionFragment : Fragment(R.layout.fragment_decision) {

    private var _binding: FragmentDecisionBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentDecisionBinding.bind(view)

        // 绑定点击事件
        binding.btnStart.setOnClickListener {
            // 防止重复点击
            binding.btnStart.isEnabled = false
            binding.tvResult.text = "思考中..."

            // 开始旋转，传入回调函数
            binding.luckyWheel.rotateToRandom { result ->
                // 动画结束后的逻辑
                binding.btnStart.isEnabled = true
                binding.tvResult.text = "就吃：$result 吧！"
                Toast.makeText(context, "决定了，吃$result！", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}