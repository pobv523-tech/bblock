package com.example.screenblock

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import androidx.core.content.ContextCompat

/** Brief transparent entry point used by the launcher and QS tile. */
class OverlayStartActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (Build.VERSION.SDK_INT >= 23 && !Settings.canDrawOverlays(this)) {
            startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:$packageName")))
            return
        }
        ContextCompat.startForegroundService(this, Intent(this, ScreenBlockOverlayService::class.java))
        finish()
    }

    override fun onResume() {
        super.onResume()
        if (Build.VERSION.SDK_INT >= 23 && Settings.canDrawOverlays(this) && !ScreenBlockState.isActive(this)) {
            ContextCompat.startForegroundService(this, Intent(this, ScreenBlockOverlayService::class.java))
            finish()
        }
    }
}
