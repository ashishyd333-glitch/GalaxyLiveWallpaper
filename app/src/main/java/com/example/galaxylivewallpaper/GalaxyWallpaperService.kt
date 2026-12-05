
package com.example.galaxylivewallpaper

import android.service.wallpaper.WallpaperService
import android.view.SurfaceHolder
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.RectF
import android.os.Handler
import android.os.Looper

class GalaxyWallpaperService : WallpaperService() {

    override fun onCreateEngine(): Engine {
        return GalaxyEngine()
    }

    inner class GalaxyEngine : Engine() {

        private val handler = Handler(Looper.getMainLooper())

        private val paint = Paint(
            Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG
        )

        private var angle = 0f
        private var visible = false

        private val galaxy: Bitmap? =
            BitmapFactory.decodeResource(
                this@GalaxyWallpaperService.resources,
                R.drawable.galaxy
            )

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

            if (visible) {
                handler.post(drawTask)
            }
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

                canvas.drawColor(Color.BLACK)

                val bitmap = galaxy ?: return

                val cx = canvas.width / 2f
                val cy = canvas.height / 2f

                val scale = minOf(
                    canvas.width.toFloat() / bitmap.width,
                    canvas.height.toFloat() / bitmap.height
                )

                val dst = RectF(
                    cx - bitmap.width * scale / 2f,
                    cy - bitmap.height * scale / 2f,
                    cx + bitmap.width * scale / 2f,
                    cy + bitmap.height * scale / 2f
                )

                canvas.save()

                canvas.rotate(angle, cx, cy)

                canvas.drawBitmap(
                    bitmap,
                    null,
                    dst,
                    paint
                )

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
            galaxy?.recycle()
            super.onDestroy()
        }
    }
}
