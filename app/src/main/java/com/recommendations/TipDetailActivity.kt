package com.recommendations

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class TipDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tip_detail)

        val day = intent.getIntExtra(EXTRA_DAY, 0)
        val titleRes = intent.getIntExtra(EXTRA_TITLE, 0)
        val descRes = intent.getIntExtra(EXTRA_DESC, 0)
        val imageRes = intent.getIntExtra(EXTRA_IMAGE, 0)

        val textDay: TextView = findViewById(R.id.textDetailDay)
        val textTitle: TextView = findViewById(R.id.textDetailTitle)
        val textDesc: TextView = findViewById(R.id.textDetailFullDesc)
        val imageView: ImageView = findViewById(R.id.imageDetail)

        textDay.text = getString(R.string.day_format, day)
        textTitle.text = getString(titleRes)
        textDesc.text = getString(descRes)
        imageView.setImageResource(imageRes)
        imageView.contentDescription = getString(titleRes)
    }

    companion object {
        const val EXTRA_DAY = "extra_day"
        const val EXTRA_TITLE = "extra_title"
        const val EXTRA_DESC = "extra_desc"
        const val EXTRA_IMAGE = "extra_image"
    }
}