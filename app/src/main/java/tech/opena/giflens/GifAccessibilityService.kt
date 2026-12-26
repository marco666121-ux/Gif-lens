package tech.opena.giflens

import android.accessibilityservice.AccessibilityService
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.provider.Settings
import android.view.Display
import android.view.View
import android.view.accessibility.AccessibilityEvent
import android.widget.Toast

class GifAccessibilityService : AccessibilityService() {

    companion object {
        @Volatile
        var instance: GifAccessibilityService? = null
            private set

        fun isEnabled(): Boolean = instance != null

        fun triggerCapture(context: Context, delayMs: Long = 120L) {
            val svc = instance
            if (svc == null) {
                Toast.makeText(
                    context.applicationContext,
                    "Turn on 'GifLens Instant Capture' in Accessibility Settings once",
                    Toast.LENGTH_LONG
                ).show()
                val settingsIntent = Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS).apply {
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                context.startActivity(settingsIntent)
                return
            }

            if (Build.VERSION.SDK_INT < Build.VERSION_CODES.R) {
                Toast.makeText(
                    context.applicationContext,
                    "Instant capture requires Android 11 or newer",
                    Toast.LENGTH_SHORT
                ).show()
                return
            }

            val mainHandler = Handler(Looper.getMainLooper())
            mainHandler.post {
                GifBubbleService.bubbleViewRef?.visibility = View.INVISIBLE
            }

            mainHandler.postDelayed({
                svc.takeScreenshot(
                    Display.DEFAULT_DISPLAY,
                    svc.mainExecutor,
                    object : TakeScreenshotCallback {
                        override fun onSuccess(screenshot: ScreenshotResult) {
                            var softBitmap: Bitmap? = null
                            try {
                                val hwBitmap = Bitmap.wrapHardwareBuffer(
                                    screenshot.hardwareBuffer,
                                    screenshot.colorSpace
                                )
                                softBitmap = hwBitmap?.copy(Bitmap.Config.ARGB_8888, false)
                                hwBitmap?.recycle()
                            } catch (_: Throwable) {
                                softBitmap = null
                            } finally {
                                runCatching { screenshot.hardwareBuffer.close() }
                            }

                            GifBubbleService.bubbleViewRef?.visibility = View.VISIBLE

                            if (softBitmap != null) {
                                CaptureOverlayActivity.pendingScreenshot = softBitmap
                                val overlayIntent = Intent(svc, CaptureOverlayActivity::class.java).apply {
                                    addFlags(
                                        Intent.FLAG_ACTIVITY_NEW_TASK or
                                            Intent.FLAG_ACTIVITY_NO_ANIMATION or
                                            Intent.FLAG_ACTIVITY_EXCLUDE_FROM_RECENTS
                                    )
                                }
                                svc.startActivity(overlayIntent)
                            } else {
                                Toast.makeText(
                                    svc.applicationContext,
                                    "Could not read captured frame",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        }

                        override fun onFailure(errorCode: Int) {
                            GifBubbleService.bubbleViewRef?.visibility = View.VISIBLE
                            Toast.makeText(
                                svc.applicationContext,
                                "Capture failed (code $errorCode). Try again.",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                )
            }, delayMs)
        }
    }

    override fun onServiceConnected() {
        super.onServiceConnected()
        instance = this
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // Not needed; service is used strictly for on-demand screenshot capture.
    }

    override fun onInterrupt() {
        // No-op
    }

    override fun onUnbind(intent: Intent?): Boolean {
        instance = null
        return super.onUnbind(intent)
    }

    override fun onDestroy() {
        instance = null
        super.onDestroy()
    }
}
