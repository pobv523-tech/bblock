package com.example.screenblock

import android.content.Intent
import android.service.quicksettings.Tile
import android.service.quicksettings.TileService

class ScreenBlockTileService : TileService() {
    override fun onStartListening() { super.onStartListening(); updateTileState() }

    override fun onClick() {
        super.onClick()
        if (ScreenBlockState.isActive(this)) {
            stopService(Intent(this, ScreenBlockOverlayService::class.java))
        } else {
            val intent = Intent(this, OverlayStartActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivityAndCollapse(intent)
        }
        qsTile?.state = if (ScreenBlockState.isActive(this)) Tile.STATE_ACTIVE else Tile.STATE_INACTIVE
        qsTile?.updateTile()
    }

    private fun updateTileState() {
        qsTile?.state = if (ScreenBlockState.isActive(this)) Tile.STATE_ACTIVE else Tile.STATE_INACTIVE
        qsTile?.label = getString(R.string.tile_label)
        qsTile?.updateTile()
    }
}
