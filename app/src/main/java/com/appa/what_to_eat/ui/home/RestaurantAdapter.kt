package com.appa.what_to_eat.ui.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.appa.what_to_eat.data.model.Restaurant
import com.appa.what_to_eat.databinding.ItemRestaurantBinding

// 继承 ListAdapter，这是 Android 官方推荐的高效方式
class RestaurantAdapter :
    ListAdapter<Restaurant, RestaurantAdapter.RestaurantViewHolder>(DiffCallback) {

    // 1. 创建 ViewHolder (持有 View 的容器)
    class RestaurantViewHolder(private val binding: ItemRestaurantBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Restaurant) {
            binding.tvShopName.text = item.name
            binding.tvShopInfo.text = "${item.rating}分 | ${item.type}"
            binding.tvShopPrice.text = item.price

            // 使用 Glide 加载网络图片
            Glide.with(binding.root.context)
                .load(item.imageUrl)
                .centerCrop()
                .into(binding.ivShopImage)
        }
    }

    // 2. 创建 View
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RestaurantViewHolder {
        val binding = ItemRestaurantBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return RestaurantViewHolder(binding)
    }

    // 3. 绑定数据
    override fun onBindViewHolder(holder: RestaurantViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    // 4. 差分比较器 (用于计算数据变化，高性能关键)
    companion object DiffCallback : DiffUtil.ItemCallback<Restaurant>() {
        override fun areItemsTheSame(oldItem: Restaurant, newItem: Restaurant): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Restaurant, newItem: Restaurant): Boolean {
            return oldItem == newItem
        }
    }
}