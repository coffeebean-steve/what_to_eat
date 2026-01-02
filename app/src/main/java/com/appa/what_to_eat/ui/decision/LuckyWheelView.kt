package com.appa.what_to_eat.ui.decision

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.ObjectAnimator
import android.content.Context
import android.graphics.*
import android.util.AttributeSet
import android.view.View
import android.view.animation.DecelerateInterpolator
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

class LuckyWheelView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null
) : View(context, attrs) {

    // 画笔
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG)

    // 数据
    private val colors = listOf(
        Color.parseColor("#FFCC80"), // 浅橙
        Color.parseColor("#FFAB91"), // 浅红
        Color.parseColor("#80CBC4"), // 浅绿
        Color.parseColor("#90CAF9"), // 浅蓝
        Color.parseColor("#CE93D8")  // 浅紫
    )
    // 默认选项，之后可以通过代码修改
    var options = listOf("火锅", "烧烤", "奶茶", "轻食", "不吃了")
        set(value) {
            field = value
            invalidate() // 数据变了，重绘
        }

    // 绘制相关参数
    private var radius = 0f
    private var centerX = 0f
    private var centerY = 0f
    private var rectF = RectF()

    init {
        textPaint.color = Color.WHITE
        textPaint.textSize = 50f
        textPaint.textAlign = Paint.Align.CENTER
        textPaint.style = Paint.Style.FILL
        textPaint.setShadowLayer(2f, 1f, 1f, Color.DKGRAY) // 文字阴影，更清晰
    }

    // 1. 确定大小
    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        centerX = w / 2f
        centerY = h / 2f
        // 半径取宽高中较小值的一半，再乘0.9留点边距
        radius = min(w, h) / 2f * 0.9f
        rectF.set(centerX - radius, centerY - radius, centerX + radius, centerY + radius)
    }

    // 2. 核心绘制逻辑
    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        if (options.isEmpty()) return

        val sweepAngle = 360f / options.size

        for (i in options.indices) {
            // --- 绘制扇形 ---
            paint.color = colors[i % colors.size]
            paint.style = Paint.Style.FILL
            // startAngle, sweepAngle, useCenter
            canvas.drawArc(rectF, i * sweepAngle, sweepAngle, true, paint)

            // --- 绘制文字 ---
            drawText(canvas, i, sweepAngle, options[i])
        }
    }

    private fun drawText(canvas: Canvas, index: Int, sweepAngle: Float, text: String) {
        // 计算当前扇形的中间角度
        val angle = Math.toRadians((index * sweepAngle + sweepAngle / 2).toDouble())

        // 计算文字位置 (半径的 3/4 处)
        val textRadius = radius * 0.75f
        val x = centerX + (textRadius * cos(angle)).toFloat()
        // 文字基线微调，这里简单处理
        val y = centerY + (textRadius * sin(angle)).toFloat() + 15f

        canvas.drawText(text, x, y, textPaint)
    }

    // 3. 开始旋转动画
    // callback: 动画结束后的回调
    fun rotateToRandom(callback: (String) -> Unit) {
        // 随机决定停在哪个选项
        val randomIndex = (options.indices).random()
        val sweepAngle = 360f / options.size

        // 计算目标角度：
        // 也就是要让该选项转到 0 度位置（假设指针在右侧）
        // 这里为了简单，我们让它转固定的圈数 + 随机偏移

        val targetAngle = 360f * 5 + (360f - (randomIndex * sweepAngle + sweepAngle/2))

        val animator = ObjectAnimator.ofFloat(this, "rotation", 0f, targetAngle)
        animator.duration = 3000 // 3秒
        animator.interpolator = DecelerateInterpolator() // 减速插值器，模拟摩擦力
        animator.addListener(object : AnimatorListenerAdapter() {
            override fun onAnimationEnd(animation: Animator) {
                // 动画结束，回调结果
                callback(options[randomIndex])
            }
        })
        animator.start()
    }
}