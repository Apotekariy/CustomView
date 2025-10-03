package com.example.customview

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View
import kotlin.random.Random

class CustomView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private var progress = 0
    private val paint = Paint().apply {
        style = Paint.Style.FILL
    }
    private var fillColor = generateRandomColor()

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        // Фон
        paint.color = Color.LTGRAY
        canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), paint)

        // Заполненная часть
        paint.color = fillColor
        val fillHeight = height * progress / 100f
        canvas.drawRect(0f, height - fillHeight, width.toFloat(), height.toFloat(), paint)
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        if (event.action == MotionEvent.ACTION_DOWN) {
            progress += 10

            if (progress >= 100) {
                progress = 0
            }

            fillColor = generateRandomColor()
            invalidate()
            return true
        }
        return super.onTouchEvent(event)
    }

    private fun generateRandomColor(): Int {
        return Color.rgb(
            Random.nextInt(256),
            Random.nextInt(256),
            Random.nextInt(256)
        )
    }
}