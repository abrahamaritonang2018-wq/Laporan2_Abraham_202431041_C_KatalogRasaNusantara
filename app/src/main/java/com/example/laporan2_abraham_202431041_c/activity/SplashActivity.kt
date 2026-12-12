package com.example.laporan2_abraham_202431041_c.activity

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.example.laporan2_abraham_202431041_c.databinding.ActivitySplashBinding

class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding
    private val splashHandler = Handler(Looper.getMainLooper())
    private val splashRunnable = Runnable {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.ivSplashLogo.alpha = 0f
        binding.ivSplashLogo.scaleX = 0.7f
        binding.ivSplashLogo.scaleY = 0.7f
        binding.ivSplashLogo.animate()
            .alpha(1f)
            .scaleX(1f)
            .scaleY(1f)
            .setDuration(900L)
            .start()

        splashHandler.postDelayed(splashRunnable, SPLASH_DELAY_MS)
    }

    override fun onDestroy() {
        splashHandler.removeCallbacks(splashRunnable)
        super.onDestroy()
    }

    companion object {
        private const val SPLASH_DELAY_MS = 2500L
    }
}