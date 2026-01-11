package com.reddev.mydevpedia

import android.os.Build
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val language = if (Build.VERSION.SDK_INT >= 33) {
            intent.getParcelableExtra("EXTRA_LANGUAGE", Language::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra("EXTRA_LANGUAGE")
        }

        if (language != null) {
            val ivDetailLogo: ImageView = findViewById(R.id.iv_detail_logo)
            val tvDetailDescription: TextView = findViewById(R.id.tv_detail_description)
            val tvHelloWorld: TextView = findViewById(R.id.tv_hello_world)

            // Set the transition name from the intent
            val transitionName = intent.getStringExtra("logo_transition_name")
            ivDetailLogo.transitionName = transitionName

            Glide.with(this)
                .load(language.logo)
                .into(ivDetailLogo)
            tvDetailDescription.text = language.description
            tvHelloWorld.text = language.helloWorld
            supportActionBar?.title = language.name
        }
    }
}