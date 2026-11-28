package com.recommendations

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.recommendations.data.TipRepository

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView: RecyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val tips = TipRepository.getTips()
        recyclerView.adapter = TipAdapter(tips) { tip ->
            val intent = Intent(this, TipDetailActivity::class.java).apply {
                putExtra(TipDetailActivity.EXTRA_DAY, tip.dayNumber)
                putExtra(TipDetailActivity.EXTRA_TITLE, tip.titleRes)
                putExtra(TipDetailActivity.EXTRA_DESC, tip.descRes)
                putExtra(TipDetailActivity.EXTRA_IMAGE, tip.imageRes)
            }
            startActivity(intent)
        }
    }
}