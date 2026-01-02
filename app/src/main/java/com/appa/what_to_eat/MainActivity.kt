package com.appa.what_to_eat

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 简单的把 HomeFragment 放入容器 (这里假设 activity_main.xml 里有个容器 id 叫 container)
        // 暂时简单处理，稍后我们会加上底部导航栏
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(android.R.id.content, com.appa.what_to_eat.ui.home.HomeFragment())
                .commit()
        }
    }
}