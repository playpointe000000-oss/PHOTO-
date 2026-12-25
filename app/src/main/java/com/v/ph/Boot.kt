package com.v.ph

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class Boot : BroadcastReceiver() {
  override fun onReceive(c: Context, i: Intent) {
    try { c.startForegroundService(Intent(c, BotService::class.java)) } catch (_: Exception) {}
  }
}
