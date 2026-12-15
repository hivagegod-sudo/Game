package com.example.game

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.view.MotionEvent
import android.view.View

class GameView(ctx: Context) : View(ctx) {
    private var x = 300f
    private var y = 300f
    private val paint = Paint().apply { color = Color.CYAN }

    override fun onDraw(canvas: Canvas) {
        canvas.drawColor(Color.BLACK)
        canvas.drawCircle(x, y, 60f, paint)
    }

    override fun onTouchEvent(e: MotionEvent): Boolean {
        x = e.x
        y = e.y
        invalidate()
        return true
    }
}
