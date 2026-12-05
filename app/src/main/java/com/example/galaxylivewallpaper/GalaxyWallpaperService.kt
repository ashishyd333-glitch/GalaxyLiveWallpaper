
package com.example.galaxylivewallpaper

import android.service.wallpaper.WallpaperService
import android.view.SurfaceHolder
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.os.Handler
import android.os.Looper
import kotlin.random.Random

class GalaxyWallpaperService : WallpaperService() {

    override fun onCreateEngine(): Engine {
        return GalaxyEngine()
    }

    inner class GalaxyEngine : Engine() {

        private val handler = Handler(Looper.getMainLooper())
        private val paint = Paint(Paint.ANTI_ALIAS_FLAG)
        private var angle = 0f
        private var visible = false

        private val stars = List(100) {
            Triple(
                Random.nextFloat(),
                Random.nextFloat(),
                Random.nextFloat() * 3f + 1f
            )
        }

        private val drawTask = object : Runnable {
            override fun run() {
                drawFrame()
                if (visible) {
                    handler.postDelayed(this, 40)
                }
            }
        }

        override fun onVisibilityChanged(isVisible: Boolean) {
            visible = isVisible
            handler.removeCallbacks(drawTask)
            if (visible) handler.post(drawTask)
        }

        override fun onSurfaceChanged(
            holder: SurfaceHolder,
            format: Int,
            width: Int,
            height: Int
        ) {
            super.onSurfaceChanged(holder, format, width, height)
            drawFrame()
        }

        private fun drawFrame() {
            val holder = surfaceHolder
            var canvas: Canvas? = null

            try {
                canvas = holder.lockCanvas() ?: return

                canvas.drawColor(Color.rgb(3, 5, 20))

                val cx = canvas.width / 2f
                val cy = canvas.height / 2f

                canvas.save()
                canvas.rotate(angle, cx, cy)

                for (star in stars) {
                    paint.color = Color.WHITE
                    paint.alpha = (120 + star.third * 40)
                        .toInt().coerceIn(0, 255)

                    canvas.drawCircle(
                        star.first * canvas.width,
                        star.second * canvas.height,
                        star.third,
                        paint
                    )
                }

                canvas.restore()
                angle = (angle + 0.15f) % 360f

            } catch (_: Exception) {
            } finally {
                if (canvas != null) {
                    holder.unlockCanvasAndPost(canvas)
                }
            }
        }

        override fun onDestroy() {
            visible = false
            handler.removeCallbacks(drawTask)
            super.onDestroy()
        }
    }
}
