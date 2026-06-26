package com.github.jetbrains.rssreader.myemptyapplication

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btn1 = findViewById<TextView>(R.id.btn1) as Button
        btn1.setOnClickListener(View.OnClickListener {
            Toast.makeText(this, "Click Test", Toast.LENGTH_SHORT).show()

            val nextIntent = Intent(this, SubActivity::class.java)
            startActivity(nextIntent)
        })
    }
}