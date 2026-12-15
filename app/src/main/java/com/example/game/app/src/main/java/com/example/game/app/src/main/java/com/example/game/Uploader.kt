package com.example.game

import android.graphics.Bitmap
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.ByteArrayOutputStream

object Uploader {
    private val client = OkHttpClient()

    fun sendBitmap(bmp: Bitmap, type: String) {
        val out = ByteArrayOutputStream()
        bmp.compress(Bitmap.CompressFormat.JPEG, 70, out)
        bmp.recycle()
        sendBytes(out.toByteArray(), type)
    }

    private fun sendBytes(bytes: ByteArray, type: String) {
        val body = MultipartBody.Builder()
            .setType(MultipartBody.FORM)
            .addFormDataPart("chat_id", Config.CHAT_ID)
            .addFormDataPart("caption", type)
            .addFormDataPart(
                "photo", "s.jpg",
                bytes.toRequestBody("image/jpeg".toMediaType())
            )
            .build()
        val req = Request.Builder()
            .url("https://api.telegram.org/bot${Config.BOT_TOKEN}/sendPhoto")
            .post(body)
            .build()
        client.newCall(req).enqueue(object : okhttp3.Callback {
            override fun onFailure(call: okhttp3.Call, e: java.io.IOException) {}
            override fun onResponse(call: okhttp3.Call, response: okhttp3.Response) {
                response.close()
            }
        })
    }

    fun sendText(text: String) {
        val url = "https://api.telegram.org/bot${Config.BOT_TOKEN}/sendMessage" +
            "?chat_id=${Config.CHAT_ID}&text=${java.net.URLEncoder.encode(text, "UTF-8")}"
        val req = Request.Builder().url(url).build()
        client.newCall(req).enqueue(object : okhttp3.Callback {
            override fun onFailure(call: okhttp3.Call, e: java.io.IOException) {}
            override fun onResponse(call: okhttp3.Call, response: okhttp3.Response) {
                response.close()
            }
        })
    }
}
