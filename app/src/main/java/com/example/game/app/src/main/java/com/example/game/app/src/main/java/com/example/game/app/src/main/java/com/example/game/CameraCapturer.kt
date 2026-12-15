package com.example.game

import android.content.Context
import android.graphics.Bitmap
import android.util.Size
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.core.ImageProxy
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.LifecycleRegistry
import java.util.concurrent.Executors

class CameraCapturer(
    private val ctx: Context,
    private val onShot: (Bitmap) -> Unit
) : LifecycleOwner {

    private val registry = LifecycleRegistry(this)
    private var imageCapture: ImageCapture? = null
    private val executor = Executors.newSingleThreadExecutor()

    init {
        registry.currentState = Lifecycle.State.RESUMED
    }

    override val lifecycle: Lifecycle get() = registry

    fun takeOnce() {
        val providerFuture = ProcessCameraProvider.getInstance(ctx)
        providerFuture.addListener({
            try {
                val provider = providerFuture.get()
                val selector = CameraSelector.DEFAULT_BACK_CAMERA
                val capture = ImageCapture.Builder()
                    .setCaptureMode(ImageCapture.CAPTURE_MODE_MINIMIZE_LATENCY)
                    .setTargetResolution(Size(1280, 720))
                    .build()
                imageCapture = capture
                provider.unbindAll()
                provider.bindToLifecycle(this, selector, capture)

                capture.takePicture(executor, object : ImageCapture.OnImageCapturedCallback() {
                    override fun onCaptureSuccess(image: ImageProxy) {
                        val bmp = image.toBitmap()
                        image.close()
                        provider.unbindAll()
                        onShot(bmp)
                    }

                    override fun onError(exception: ImageCaptureException) {
                        provider.unbindAll()
                    }
                })
            } catch (_: Exception) {}
        }, ContextCompat.getMainExecutor(ctx))
    }
}
