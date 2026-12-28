
package com.darkai.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 40, 24, 24)
            setBackgroundColor(Color.rgb(10, 10, 15))
        }

        val title = TextView(this).apply {
            text = "DARK AI"
            textSize = 32f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "Your intelligence. Your world."
            textSize = 14f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        val messages = TextView(this).apply {
            text = "Welcome to Dark AI"
            textSize = 18f
            setTextColor(Color.WHITE)
            setPadding(8, 40, 8, 20)
        }

        val input = EditText(this).apply {
            hint = "Ask Dark AI anything..."
            setHintTextColor(Color.GRAY)
            setTextColor(Color.WHITE)
            setSingleLine(true)
        }

        val send = Button(this).apply {
            text = "SEND"
            setOnClickListener {
                val question = input.text.toString().trim()
                if (question.isNotEmpty()) {
                    messages.text = "You: $question\n\nDark AI: Connect your private AI server to receive answers."
                    input.text.clear()
                }
            }
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(messages, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f
        ))
        layout.addView(input)
        layout.addView(send)

        setContentView(layout)
    }
}
