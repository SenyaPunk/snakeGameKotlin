package com.example.snakegamekotlin

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.MotionEvent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity2 : AppCompatActivity() {
    @SuppressLint("ClickableViewAccessibility")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)

        val game = findViewById<GameView>(R.id.game)

        var startX = 0f
        var startY = 0f

        game.setOnTouchListener { v, event ->
            when (event.action) {
                MotionEvent.ACTION_DOWN -> {
                    startX = event.x
                    startY = event.y
                }
                MotionEvent.ACTION_UP -> {
                    val dx = event.x - startX
                    val dy = event.y - startY

                    if (Math.abs(dx) > Math.abs(dy) ) {
                        if (dx > 0) game.setDirection(1, 0) else game.setDirection(-1, 0)
                    } else  {
                        if (dy > 0) game.setDirection(0, 1) else game.setDirection(0, -1)
                    }
                }
            }
            true
        }
    }
}