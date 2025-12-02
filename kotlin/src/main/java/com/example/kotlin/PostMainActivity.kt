package com.example.kotlin

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView
import android.widget.Button
import android.widget.Toast


class PostMainActivity : AppCompatActivity() {
    private var mCount = 0 ;


    private lateinit var mShowCountTextView: TextView

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.btap_main)

        mShowCountTextView = findViewById(R.id.textView)
        val buttonToast = findViewById<Button>(R.id.Toast)
        val buttonCount = findViewById<Button>(R.id.Count)


        buttonToast.setOnClickListener {
            Toast.makeText(this, R.string.toast_message, Toast.LENGTH_SHORT).show()
        }

        buttonCount.setOnClickListener {
            mCount++
            mShowCountTextView.text = mCount.toString()
        }
    }

}