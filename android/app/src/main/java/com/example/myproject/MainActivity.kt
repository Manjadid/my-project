package com.example.myproject

import android.app.Activity
import android.os.Bundle
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(TextView(this).apply {
            text = "Android project is ready"
            textSize = 20f
            setPadding(32, 32, 32, 32)
        })
    }
}
