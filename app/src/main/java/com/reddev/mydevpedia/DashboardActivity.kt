package com.reddev.mydevpedia

import android.animation.ObjectAnimator
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityOptionsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import kotlin.math.cos
import kotlin.math.sin

class DashboardActivity : AppCompatActivity() {

    private lateinit var rvLanguages: RecyclerView
    private var list: ArrayList<Language> = arrayListOf()

    private var isFabMenuOpen = false
    private lateinit var fabMenu: FloatingActionButton
    private lateinit var fabHistory: FloatingActionButton
    private lateinit var fabAbout: FloatingActionButton
    private lateinit var fabMusic: FloatingActionButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        MusicPlayer.start(this)

        val tvGreeting = findViewById<TextView>(R.id.tv_greeting)
        val name = intent.getStringExtra("USER_NAME")
        tvGreeting.text = "Halo, Programmer $name!"

        rvLanguages = findViewById(R.id.rv_languages)
        rvLanguages.setHasFixedSize(true)
        list.addAll(LanguagesData.listData)

        // Initialize FABs
        fabMenu = findViewById(R.id.fab_menu)
        fabHistory = findViewById(R.id.fab_history)
        fabAbout = findViewById(R.id.fab_about)
        fabMusic = findViewById(R.id.fab_music)

        setupFabClickListeners()
        showRecyclerList()
        updateMusicFabIcon()
    }

    private fun setupFabClickListeners() {
        fabMenu.setOnClickListener { toggleFabMenu() }
        fabHistory.setOnClickListener { startActivity(Intent(this, HistoryActivity::class.java)) }
        fabAbout.setOnClickListener { startActivity(Intent(this, AboutActivity::class.java)) }
        fabMusic.setOnClickListener {
            MusicPlayer.toggle()
            updateMusicFabIcon()
        }
    }

    private fun toggleFabMenu() {
        isFabMenuOpen = !isFabMenuOpen
        fabMenu.setImageResource(if (isFabMenuOpen) R.drawable.ic_close else R.drawable.ic_add)

        val radius = 300f // Radius sebaran agar tidak tumpang tindih
        val fabs = listOf(fabMusic, fabHistory, fabAbout)
        
        // Sudut 0 derajat = Kiri, 90 derajat = Atas
        val startAngle = 0.0 
        val endAngle = 90.0
        val angleIncrement = (endAngle - startAngle) / (fabs.size - 1)

        fabs.forEachIndexed { index, fab ->
            val angle = startAngle + (index * angleIncrement)
            val angleRad = Math.toRadians(angle)

            // Kita gunakan -cos untuk X (ke kiri) dan -sin untuk Y (ke atas)
            val targetX = -radius * cos(angleRad).toFloat()
            val targetY = -radius * sin(angleRad).toFloat()

            if (isFabMenuOpen) {
                fab.visibility = View.VISIBLE
                fab.isClickable = true
                fab.animate()
                    .translationX(targetX)
                    .translationY(targetY)
                    .alpha(1f)
                    .setDuration(400)
                    .start()
            } else {
                fab.isClickable = false
                fab.animate()
                    .translationX(0f)
                    .translationY(0f)
                    .alpha(0f)
                    .setDuration(400)
                    .start()
            }
        }
    }

    private fun updateMusicFabIcon() {
        if (MusicPlayer.isPlaying) {
            fabMusic.setImageResource(R.drawable.ic_music)
        } else {
            fabMusic.setImageResource(R.drawable.ic_music_off)
        }
    }

    private fun showRecyclerList() {
        rvLanguages.layoutManager = LinearLayoutManager(this)
        val listLanguageAdapter = ListLanguageAdapter(list)
        rvLanguages.adapter = listLanguageAdapter

        listLanguageAdapter.setOnItemClickCallback(object : ListLanguageAdapter.OnItemClickCallback {
            override fun onItemClicked(data: Language, logoView: View) {
                val intent = Intent(this@DashboardActivity, DetailActivity::class.java).apply {
                    putExtra("EXTRA_LANGUAGE", data)
                    putExtra("logo_transition_name", logoView.transitionName)
                }

                val options = ActivityOptionsCompat.makeSceneTransitionAnimation(
                    this@DashboardActivity, 
                    logoView, 
                    logoView.transitionName
                )
                startActivity(intent, options.toBundle())
            }
        })
    }

    override fun onDestroy() {
        super.onDestroy()
        if (isFinishing) {
            MusicPlayer.stop()
        }
    }
}
