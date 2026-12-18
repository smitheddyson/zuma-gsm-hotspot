package com.zumagsm.hotspot

import android.app.Activity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.*
import android.graphics.Color
import android.content.res.ColorStateList
import android.view.Gravity
import android.view.ViewGroup
import java.net.NetworkInterface
import java.net.Inet4Address

class MainActivity : Activity() {

    private var adServer: AdServer? = null

    private lateinit var status: TextView
    private lateinit var address: TextView
    private lateinit var visitsView: TextView
    private lateinit var clientsView: TextView
    private lateinit var recentView: TextView
    private lateinit var startButton: Button

    private val dashboardHandler = Handler(Looper.getMainLooper())

    private val dashboardRefresh = object : Runnable {
        override fun run() {
            refreshDashboard()
            dashboardHandler.postDelayed(this, 2000)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val dark = Color.rgb(15, 23, 42)
        val gold = Color.rgb(245, 178, 35)
        val white = Color.WHITE

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.TOP
            setPadding(22, 25, 22, 30)
            setBackgroundColor(dark)
        }

        val heading = TextView(this).apply {
            text = "ZUMA GSM"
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
            setPadding(0, 5, 0, 20)
        }

        status = TextView(this).apply {
            text = "System ready"
            textSize = 17f
            setTextColor(white)
            gravity = Gravity.CENTER
            setPadding(0, 15, 0, 15)
        }

        address = TextView(this).apply {
            text = "Advertising page: Not running"
            textSize = 15f
            setTextColor(gold)
            gravity = Gravity.CENTER
            setPadding(0, 10, 0, 20)
        }

        startButton = Button(this).apply {
            text = "START ADVERTISING SERVER"
            backgroundTintList = ColorStateList.valueOf(gold)
            setTextColor(Color.BLACK)
        }

        val stopButton = Button(this).apply {
            text = "STOP SERVER"
            setTextColor(white)
        }

        val dashboardTitle = TextView(this).apply {
            text = "VISITOR MANAGEMENT DASHBOARD"
            textSize = 20f
            setTextColor(gold)
            gravity = Gravity.CENTER
            setTypeface(null, android.graphics.Typeface.BOLD)
            setPadding(0, 30, 0, 20)
        }

        visitsView = createPanel("TOTAL PAGE VISITS\n0")
        clientsView = createPanel("UNIQUE CLIENT IPs\n0")
        recentView = createPanel("RECENT VISITS\nNo visits recorded yet")

        val info = TextView(this).apply {
            text = "Promote ZUMA GSM whenever visitors connect.\n\nMobile Phones • Phone Accessories\nPhone Repairs • Electronic Products"
            textSize = 14f
            setTextColor(white)
            gravity = Gravity.CENTER
            setPadding(0, 25, 0, 10)
        }

        startButton.setOnClickListener {
            try {
                if (adServer == null) {
                    val server = AdServer()
                    server.start(
                        fi.iki.elonen.NanoHTTPD.SOCKET_READ_TIMEOUT,
                        false
                    )
                    adServer = server
                }

                val ip = getLocalIpAddress()
                val url = "http://$ip:8080"

                status.text = "Advertising server is running"
                address.text = "Visitor page:\n$url"
                startButton.isEnabled = false
                refreshDashboard()

            } catch (e: Exception) {
                status.text = "Server error: ${e.message}"
                adServer?.stop()
                adServer = null
                startButton.isEnabled = true
            }
        }

        stopButton.setOnClickListener {
            adServer?.stop()
            adServer = null
            status.text = "Advertising server stopped"
            address.text = "Advertising page: Not running"
            startButton.isEnabled = true
        }

        layout.addView(heading)
        layout.addView(subtitle)
        layout.addView(status)
        layout.addView(address)

        layout.addView(
            startButton,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )

        layout.addView(stopButton)
        layout.addView(dashboardTitle)
        layout.addView(visitsView)
        layout.addView(clientsView)
        layout.addView(recentView)
        layout.addView(info)

        val scrollView = ScrollView(this).apply {
            setFillViewport(true)
            setBackgroundColor(dark)
            addView(layout)
        }

        setContentView(scrollView)

        dashboardHandler.post(dashboardRefresh)
    }

    private fun createPanel(initialText: String): TextView {
        return TextView(this).apply {
            text = initialText
            textSize = 17f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(15, 22, 15, 22)
            setBackgroundColor(Color.rgb(30, 45, 65))

            val params = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
            params.setMargins(0, 7, 0, 7)
            layoutParams = params
        }
    }

    private fun refreshDashboard() {
        val stats = adServer?.getDashboardStats() ?: return

        visitsView.text = "TOTAL PAGE VISITS\n${stats.pageVisits}"

        clientsView.text =
            "UNIQUE CLIENT IPs\n${stats.uniqueClients}"

        recentView.text = if (stats.recentVisits.isEmpty()) {
            "RECENT VISITS\nNo visits recorded yet"
        } else {
            "RECENT VISITS\n\n" +
                stats.recentVisits.joinToString("\n")
        }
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
        dashboardHandler.removeCallbacks(dashboardRefresh)
        adServer?.stop()
        adServer = null
        super.onDestroy()
    }
}
