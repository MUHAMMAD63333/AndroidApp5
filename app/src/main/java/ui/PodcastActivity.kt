package com.muhammada.sperpodcast.ui

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.muhammada.sperpodcast.R
import com.muhammada.sperpodcast.model.Podcast

class PodcastActivity : AppCompatActivity() {

    private val allPodcasts = listOf(
        Podcast("Tech Talk Daily", "Tech Network"),
        Podcast("Android Basics", "Mobile Academy"),
        Podcast("Design Podcast", "UI Studio"),
        Podcast("Business News", "Market Media"),
        Podcast("Science Weekly", "Lab Radio")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_podcast)

        val etSearch = findViewById<EditText>(R.id.etSearch)
        val btnSearch = findViewById<Button>(R.id.btnSearch)
        val rv = findViewById<RecyclerView>(R.id.rvPodcasts)

        val adapter = PodcastAdapter(allPodcasts) {
            Toast.makeText(this, "Clicked: ${it.name}", Toast.LENGTH_SHORT).show()
        }

        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = adapter

        btnSearch.setOnClickListener {
            val term = etSearch.text.toString().trim()
            val filtered = if (term.isEmpty()) {
                allPodcasts
            } else {
                allPodcasts.filter {
                    it.name.contains(term, ignoreCase = true) ||
                            it.artist.contains(term, ignoreCase = true)
                }
            }
            adapter.update(filtered)
        }
    }
}
