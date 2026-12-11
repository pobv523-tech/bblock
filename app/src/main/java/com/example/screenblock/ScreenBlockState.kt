package com.example.screenblock

import android.content.Context

internal object ScreenBlockState {
    const val PREFS = "screen_block_state"
    const val KEY_ACTIVE = "active"
    const val ACTION_EXIT = "com.example.screenblock.ACTION_EXIT"

    fun isActive(context: Context): Boolean =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getBoolean(KEY_ACTIVE, false)

    fun setActive(context: Context, active: Boolean) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit().putBoolean(KEY_ACTIVE, active).apply()
    }
}
