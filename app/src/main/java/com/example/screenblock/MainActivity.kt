package com.example.screenblock

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        findViewById<android.widget.Button>(R.id.btnScreenOff).setOnClickListener {
            if (ScreenBlockState.isActive(this)) stopService(Intent(this, ScreenBlockOverlayService::class.java))
            else startActivity(Intent(this, OverlayStartActivity::class.java))
        }
    }
}
