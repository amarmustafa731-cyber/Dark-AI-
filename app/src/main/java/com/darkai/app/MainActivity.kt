
package com.darkai.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.*

class MainActivity : Activity() {

    private lateinit var messages: TextView
    private lateinit var input: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.rgb(10, 10, 15)
        window.navigationBarColor = Color.rgb(10, 10, 15)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 32, 24, 20)
            setBackgroundColor(Color.rgb(10, 10, 15))
        }

        val title = TextView(this).apply {
            text = "DARK AI"
            textSize = 32f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(0, 20, 0, 8)
        }

        val subtitle = TextView(this).apply {
            text = "YOUR INTELLIGENCE. YOUR WORLD."
            textSize = 12f
            setTextColor(Color.rgb(130, 130, 160))
            gravity = Gravity.CENTER
        }

        val divider = View(this).apply {
            setBackgroundColor(Color.rgb(65, 65, 90))
        }

        messages = TextView(this).apply {
            text = "Welcome to DARK AI.\n\nYour personal AI assistant is ready."
            textSize = 17f
            setTextColor(Color.WHITE)
            setPadding(12, 24, 12, 24)
            gravity = Gravity.TOP
        }

        val scroll = ScrollView(this).apply {
            addView(messages)
        }

        input = EditText(this).apply {
            hint = "Ask Dark AI anything..."
            setHintTextColor(Color.GRAY)
            setTextColor(Color.WHITE)
            textSize = 16f
            setSingleLine(true)
            setPadding(16, 12, 16, 12)
            setBackgroundColor(Color.rgb(30, 30, 42))
        }

        val send = Button(this).apply {
            text = "SEND"
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.rgb(75, 45, 125))

            setOnClickListener {
                val question = input.text.toString().trim()

                if (question.isNotEmpty()) {
                    messages.append("\n\nYOU:\n$question")
                    messages.append(
                        "\n\nDARK AI:\nYour private AI server is not connected yet."
                    )
                    input.text.clear()
                    scroll.post {
                        scroll.fullScroll(View.FOCUS_DOWN)
                    }
                }
            }
        }

        root.addView(title)
        root.addView(subtitle)

        root.addView(divider, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, 2
        ).apply {
            topMargin = 20
            bottomMargin = 12
        })

        root.addView(scroll, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f
        ))

        root.addView(input)
        root.addView(send)

        setContentView(root)
    }
}
