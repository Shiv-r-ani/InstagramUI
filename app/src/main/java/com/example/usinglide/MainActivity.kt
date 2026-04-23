package com.example.usinglide

import android.net.Uri
import android.os.Bundle
import android.widget.VideoView
import androidx.appcompat.app.AppCompatActivity
import android.media.MediaPlayer

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val video = findViewById<VideoView>(R.id.vidio)
        val uri = Uri.parse("android.resource://$packageName/${R.raw.foodvid}")
        val videoView = findViewById<VideoView>(R.id.vidio)
        videoView.setOnPreparedListener { mp ->
            mp.setVideoScalingMode(MediaPlayer.VIDEO_SCALING_MODE_SCALE_TO_FIT_WITH_CROPPING)
            mp.isLooping = true
            videoView.start()
        }

        video.setVideoURI(uri)

        video.setOnPreparedListener { mp ->
            mp.setVolume(0f, 0f)
            video.start()
        }

        video.setOnCompletionListener {
            video.start()
        }

    }
}