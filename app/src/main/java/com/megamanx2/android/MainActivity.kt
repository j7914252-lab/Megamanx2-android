package com.megamanx2.android

import android.app.Activity
import android.os.Bundle
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val text = TextView(this)
        text.text = "MEGA MAN X2"
        text.textSize = 32f
        text.gravity = android.view.Gravity.CENTER

        setContentView(text)
    }
}
