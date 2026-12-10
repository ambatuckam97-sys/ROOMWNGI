
package com.roomwangi.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {

    private val backgroundColor = Color.rgb(8, 17, 38)
    private val cardColor = Color.rgb(17, 35, 68)
    private val accentColor = Color.rgb(56, 189, 248)
    private val whiteColor = Color.WHITE
    private val mutedColor = Color.rgb(160, 180, 205)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = backgroundColor
        window.navigationBarColor = backgroundColor

        val scroll = ScrollView(this)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(22), dp(35), dp(22), dp(30))
            setBackgroundColor(backgroundColor)
        }

        val brand = TextView(this).apply {
            text = "ROOM WANGI"
            textSize = 30f
            setTextColor(accentColor)
            gravity = Gravity.CENTER
            setTypeface(null, 1)
        }

        val subtitle = TextView(this).apply {
            text = "CAMBODIA NETWORK"
            textSize = 12f
            setTextColor(mutedColor)
            gravity = Gravity.CENTER
        }

        val status = TextView(this).apply {
            text = "● DISCONNECTED"
            textSize = 14f
            setTextColor(Color.rgb(255, 190, 80))
            gravity = Gravity.CENTER
            setPadding(0, dp(28), 0, dp(20))
        }

        val ping = TextView(this).apply {
            text = "-- ms"
            textSize = 38f
            setTextColor(whiteColor)
            gravity = Gravity.CENTER
            setTypeface(null, 1)
        }

        val pingLabel = TextView(this).apply {
            text = "CURRENT LATENCY"
            textSize = 11f
            setTextColor(mutedColor)
            gravity = Gravity.CENTER
        }

        layout.addView(brand)
        layout.addView(subtitle)
        layout.addView(status)
        layout.addView(ping)
        layout.addView(pingLabel)

        layout.addView(createCard(
            "SELECTED SERVER",
            "Cambodia VPN Endpoint",
            "Server belum dikonfigurasi"
        ))

        layout.addView(createCard(
            "NETWORK MONITOR",
            "Ping: --",
            "Jitter: --     Packet Loss: --"
        ))

        val connectButton = Button(this).apply {
            text = "CONNECT"
            textSize = 16f
            isEnabled = false
            alpha = 0.65f
        }

        layout.addView(
            connectButton,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                dp(55)
            ).apply {
                topMargin = dp(25)
            }
        )

        val note = TextView(this).apply {
            text = "VPN belum aktif. Endpoint Kamboja perlu dikonfigurasi terlebih dahulu."
            textSize = 12f
            setTextColor(mutedColor)
            gravity = Gravity.CENTER
            setPadding(0, dp(15), 0, 0)
        }

        layout.addView(note)

        scroll.addView(layout)
        setContentView(scroll)
    }

    private fun createCard(
        title: String,
        lineOne: String,
        lineTwo: String
    ): LinearLayout {

        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(17), dp(16), dp(17), dp(16))
            setBackgroundColor(cardColor)
        }

        fun addText(value: String, size: Float, color: Int) {
            card.addView(TextView(this).apply {
                text = value
                textSize = size
                setTextColor(color)
                setPadding(0, dp(3), 0, dp(5))
            })
        }

        addText(title, 12f, accentColor)
        addText(lineOne, 16f, whiteColor)
        addText(lineTwo, 12f, mutedColor)

        card.layoutParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        ).apply {
            topMargin = dp(16)
        }

        return card
    }

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }
}
