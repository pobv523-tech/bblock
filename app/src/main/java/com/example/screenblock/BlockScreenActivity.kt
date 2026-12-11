package com.example.screenblock

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Bundle
import android.view.MotionEvent
import android.view.WindowManager
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import kotlin.math.abs

/** Black overlay. A deliberate drag in any direction dismisses it. */
class BlockScreenActivity : AppCompatActivity() {
    private var downX = 0f
    private var downY = 0f
    private var dismissed = false

    private val exitReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            if (intent?.action == ScreenBlockState.ACTION_EXIT) finish()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_block_screen)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        window.attributes = window.attributes.apply { screenBrightness = 0.0f }
        ScreenBlockState.setActive(this, true)
        ContextCompat.registerReceiver(
            this, exitReceiver, IntentFilter(ScreenBlockState.ACTION_EXIT),
            ContextCompat.RECEIVER_NOT_EXPORTED
        )
    }

    override fun dispatchTouchEvent(event: MotionEvent): Boolean {
        when (event.actionMasked) {
            MotionEvent.ACTION_DOWN -> {
                downX = event.x
                downY = event.y
                return true
            }
            MotionEvent.ACTION_UP -> {
                val dx = event.x - downX
                val dy = event.y - downY
                val threshold = 48f * resources.displayMetrics.density
                if (abs(dx) >= threshold || abs(dy) >= threshold) finish()
                return true
            }
            else -> return true
        }
    }

    override fun onBackPressed() {
        // Back is intentionally ignored; drag or Quick Settings tile exits.
    }

    override fun onDestroy() {
        try { unregisterReceiver(exitReceiver) } catch (_: IllegalArgumentException) { }
        ScreenBlockState.setActive(this, false)
        super.onDestroy()
    }
}
