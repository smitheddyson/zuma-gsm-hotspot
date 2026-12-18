package com.rextech.hotspot

import android.app.Activity
import android.os.Bundle
import android.widget.*
import android.graphics.Color
import android.content.res.ColorStateList
import android.view.Gravity
import android.view.ViewGroup
import java.net.NetworkInterface
import java.net.Inet4Address

class MainActivity : Activity() {

    private var adServer: AdServer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val dark = Color.rgb(15, 23, 42)
        val gold = Color.rgb(245, 178, 35)
        val white = Color.WHITE

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(25, 30, 25, 30)
            setBackgroundColor(dark)
        }

        val heading = TextView(this).apply {
            text = "REX TECH"
            textSize = 34f
            setTextColor(gold)
            gravity = Gravity.CENTER
            setTypeface(null, android.graphics.Typeface.BOLD)
        }

        val subtitle = TextView(this).apply {
            text = "HOTSPOT ADVERTISING SYSTEM"
            textSize = 15f
            setTextColor(white)
            gravity = Gravity.CENTER
        }

        val status = TextView(this).apply {
            text = "System ready"
            textSize = 17f
            setTextColor(white)
            gravity = Gravity.CENTER
            setPadding(0, 30, 0, 20)
        }

        val address = TextView(this).apply {
            text = "Advertising page: Not running"
            textSize = 15f
            setTextColor(gold)
            gravity = Gravity.CENTER
            setPadding(0, 10, 0, 20)
        }

        val startButton = Button(this).apply {
            text = "START ADVERTISING SERVER"
            backgroundTintList = ColorStateList.valueOf(gold)
            setTextColor(Color.BLACK)
        }

        val stopButton = Button(this).apply {
            text = "STOP SERVER"
            setTextColor(white)
        }

        startButton.setOnClickListener {
            try {
                if (adServer == null) {
                    adServer = AdServer()
                    adServer!!.start(
                        fi.iki.elonen.NanoHTTPD.SOCKET_READ_TIMEOUT,
                        false
                    )
                }

                val ip = getLocalIpAddress()
                val url = "http://$ip:8080"

                status.text = "Advertising server is running"
                address.text = "Visitor page:\n$url"
                startButton.isEnabled = false

            } catch (e: Exception) {
                status.text = "Server error: ${e.message}"
                adServer = null
            }
        }

        stopButton.setOnClickListener {
            adServer?.stop()
            adServer = null
            status.text = "Advertising server stopped"
            address.text = "Advertising page: Not running"
            startButton.isEnabled = true
        }

        val info = TextView(this).apply {
            text = "Promote your business whenever visitors connect.\n\nElectrical Installation • Solar Systems • CCTV\nPhone Repairs • Website Development"
            textSize = 15f
            setTextColor(white)
            gravity = Gravity.CENTER
            setPadding(0, 30, 0, 0)
        }

        layout.addView(heading)
        layout.addView(subtitle)
        layout.addView(status)
        layout.addView(address)

        layout.addView(startButton, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        ))

        layout.addView(stopButton)
        layout.addView(info)

        setContentView(layout)
    }

    private fun getLocalIpAddress(): String {
        try {
            val interfaces = NetworkInterface.getNetworkInterfaces()

            while (interfaces.hasMoreElements()) {
                val networkInterface = interfaces.nextElement()
                val addresses = networkInterface.inetAddresses

                while (addresses.hasMoreElements()) {
                    val address = addresses.nextElement()

                    if (address is Inet4Address &&
                        !address.isLoopbackAddress &&
                        !address.isLinkLocalAddress
                    ) {
                        return address.hostAddress ?: "127.0.0.1"
                    }
                }
            }
        } catch (_: Exception) {
        }

        return "127.0.0.1"
    }

    override fun onDestroy() {
        adServer?.stop()
        adServer = null
        super.onDestroy()
    }
}
