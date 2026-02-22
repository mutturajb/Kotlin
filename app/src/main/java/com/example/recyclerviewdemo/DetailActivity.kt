package com.example.recyclerviewdemo

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detail)

        val detailTitle: TextView = findViewById(R.id.detailTitle)
        val detailImage: ImageView = findViewById(R.id.detailImage)
        val detailDesc: TextView = findViewById(R.id.detailDesc)

        val bundle: Bundle? = intent.extras
        if (bundle != null) {
            val data = bundle.getParcelable<DataClass>("android")
            if (data != null) {
                detailTitle.text = data.dataTitle
                detailImage.setImageResource(data.dataDetailImage)
                detailDesc.text = data.dataDesc
            }
        }
    }
}