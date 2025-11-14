package com.example.snakegamekotlin

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.icu.number.IntegerWidth
import android.util.AttributeSet
import android.view.SurfaceHolder
import android.view.SurfaceView
import kotlin.concurrent.thread

class GameView(context: Context, attrs: AttributeSet?=null): SurfaceView(context, attrs), SurfaceHolder.Callback {
    private var gameThreadRunning = false

    private val snake = mutableListOf<Pair<Int, Int>>()
    private var dirX = 1
    private var dirY = 0

    private var foodX = 5
    private var foodY = 5

    private val paint = Paint().apply {
        color = Color.GREEN
        style = Paint.Style.FILL
    }
    private val foodPaint = Paint().apply {
        color = Color.YELLOW
        style = Paint.Style.FILL
    }

    private val cell = 40

    init {
        holder.addCallback(this)
        resetGame()
    }

    private fun resetGame() {
        snake.clear()
        snake.add(Pair(5, 5))
        snake.add(Pair(4, 5))
        snake.add(Pair(3, 5))
        spawnFood()
    }

    override fun surfaceCreated(holder: SurfaceHolder) {
        gameThreadRunning = true

        thread {
            while (gameThreadRunning) {
                update()
                drawGame()
                Thread.sleep(150)
            }
        }
    }
    override fun surfaceChanged(holder: SurfaceHolder, format: Int, width: Int, height: Int) {}
    override fun surfaceDestroyed(holder: SurfaceHolder) {
        gameThreadRunning = false
    }



    private fun update() {
        val head = snake.first()
        val newX = head.first + dirX
        val newY = head.second + dirY

        snake.add(0, Pair(newX, newY))

        if (newX == foodX && newY == foodY) {
            spawnFood()
        } else {
            snake.removeLast()
        }
    }


    private fun spawnFood() {
        foodX = (1..20).random()
        foodY = (1..20).random()
    }

    private fun drawGame() {
        val canvas = holder.lockCanvas() ?: return

        canvas.drawColor(Color.BLACK)

        for ((x, y) in snake) {
            canvas.drawRect(
                (x * cell).toFloat(),
                (y*cell).toFloat(),
                ((x + 1) * cell).toFloat(),
                ((y + 1) * cell).toFloat(),
                paint
            )
        }

        canvas.drawRect(
            (foodX * cell).toFloat(),
            (foodY * cell).toFloat(),
            ((foodX + 1) * cell).toFloat(),
            ((foodY + 1) * cell).toFloat(),
            foodPaint
        )

        holder.unlockCanvasAndPost(canvas)
    }

    fun setDirection(dx: Int, dy: Int) {
        dirX = dx
        dirY = dy
    }
}