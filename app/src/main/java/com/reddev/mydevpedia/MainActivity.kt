package com.reddev.mydevpedia

import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.content.Intent
import android.graphics.drawable.AnimationDrawable
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Mengambil layout utama dan memulai animasi background
        val constraintLayout = findViewById<ConstraintLayout>(R.id.main_layout)
        val animationDrawable = constraintLayout.background as AnimationDrawable
        animationDrawable.setEnterFadeDuration(2000)
        animationDrawable.setExitFadeDuration(2000)
        animationDrawable.start()

        val etName = findViewById<EditText>(R.id.et_name)
        val btnLogin = findViewById<Button>(R.id.btn_login)
        val tvTitle = findViewById<TextView>(R.id.tv_title)

        playAnimation(tvTitle, etName, btnLogin)

        btnLogin.setOnClickListener {
            val name = etName.text.toString()
            if (name.isEmpty()) {
                etName.error = "Nama tidak boleh kosong"
                return@setOnClickListener
            }
            val intent = Intent(this, DashboardActivity::class.java)
            intent.putExtra("USER_NAME", name)
            startActivity(intent)
            finish()
        }
    }

    private fun playAnimation(vararg views: View) {
        val animatorSet = AnimatorSet()
        val objectAnimators = views.map { view ->
            ObjectAnimator.ofFloat(view, View.ALPHA, 0f, 1f).apply {
                duration = 500
            }
        }.toTypedArray()
        
        animatorSet.playSequentially(*objectAnimators)
        animatorSet.start()
    }
}
