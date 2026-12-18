package com.zumagsm.hotspot

import fi.iki.elonen.NanoHTTPD
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class AdServer : NanoHTTPD("0.0.0.0", 8080) {

    data class DashboardStats(
        val pageVisits: Int,
        val uniqueClients: Int,
        val recentVisits: List<String>
    )

    private val statsLock = Any()
    private val clientAddresses = mutableSetOf<String>()
    private val recentVisits = mutableListOf<String>()
    private var pageVisits = 0

    fun getDashboardStats(): DashboardStats {
        synchronized(statsLock) {
            return DashboardStats(
                pageVisits = pageVisits,
                uniqueClients = clientAddresses.size,
                recentVisits = recentVisits.toList().asReversed()
            )
        }
    }

    private fun recordVisit(ipAddress: String?) {
        synchronized(statsLock) {
            pageVisits++

            if (!ipAddress.isNullOrBlank()) {
                clientAddresses.add(ipAddress)
            }

            val time = SimpleDateFormat(
                "HH:mm:ss",
                Locale.getDefault()
            ).format(Date())

            recentVisits.add("Advertisement opened at $time")

            while (recentVisits.size > 5) {
                recentVisits.removeAt(0)
            }
        }
    }

    override fun serve(session: IHTTPSession): Response {
        if (session.method == Method.GET && session.uri == "/") {
            recordVisit(session.remoteIpAddress)
        }

        val html = """
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<meta name="theme-color" content="#101827">
<title>ZUMA GSM | Mobile Phones & Accessories</title>

<style>
* { box-sizing: border-box; }

body {
    margin: 0;
    background: #080e19;
    color: #fff;
    font-family: Arial, sans-serif;
}

header {
    text-align: center;
    padding: 38px 15px;
    background: linear-gradient(135deg,#101827,#063b65);
    border-bottom: 3px solid #eab308;
}

.logo {
    font-size: 43px;
    font-weight: 900;
    color: #fbbf24;
    letter-spacing: 2px;
}

.tagline {
    font-size: 17px;
    font-weight: bold;
    margin-top: 10px;
}

.slogan {
    color: #facc15;
    margin-top: 13px;
    font-style: italic;
    line-height: 1.6;
}

main {
    width: 100%;
    max-width: 850px;
    padding: 22px 16px;
    margin: auto;
}

h2 {
    text-align: center;
    color: #fbbf24;
}

.intro {
    text-align: center;
    line-height: 1.7;
    color: #e2e8f0;
}

.services {
    display: grid;
    grid-template-columns: repeat(auto-fit,minmax(145px,1fr));
    gap: 12px;
}

.service {
    background: #172437;
    border: 1px solid #475569;
    border-radius: 12px;
    padding: 18px 10px;
    text-align: center;
}

.service .symbol {
    font-size: 32px;
}

.service h3 {
    color: #fbbf24;
    font-size: 16px;
}

.service p {
    font-size: 14px;
    line-height: 1.5;
    color: #e2e8f0;
}

.contact {
    margin-top: 28px;
    padding: 22px;
    background: #142238;
    border: 1px solid #eab308;
    border-radius: 14px;
}

.contact p {
    line-height: 1.8;
    overflow-wrap: anywhere;
}

a {
    color: #facc15;
    text-decoration: none;
    font-weight: bold;
}

.actions {
    display: grid;
    grid-template-columns: repeat(auto-fit,minmax(135px,1fr));
    gap: 10px;
    margin-top: 20px;
}

.actions a {
    display: block;
    background: #eab308;
    color: #111827;
    padding: 14px 8px;
    border-radius: 8px;
    text-align: center;
}

.actions a.whatsapp {
    background: #168b52;
    color: white;
}

footer {
    text-align: center;
    padding: 25px 12px;
    color: #facc15;
    font-weight: bold;
    border-top: 2px solid #eab308;
    margin-top: 25px;
    line-height: 1.8;
}
</style>
</head>

<body>

<header>
    <div class="logo">ZUMA GSM</div>
    <div class="tagline">Mobile Phones • Accessories • Technology</div>
    <div class="slogan">
        Your Trusted Mobile Technology Store<br>
        A sua loja de confiança em tecnologia móvel
    </div>
</header>

<main>

    <h2>Welcome to ZUMA GSM</h2>

    <p class="intro">
        Discover mobile phones, accessories and reliable phone services
        at ZUMA GSM in Praia, Cabo Verde.
        <br>
        Encontre telemóveis, acessórios e serviços de confiança
        na ZUMA GSM, na Praia, Cabo Verde.
    </p>

    <h2>Our Services | Os Nossos Serviços</h2>

    <div class="services">

        <div class="service">
            <div class="symbol">📱</div>
            <h3>Mobile Phones</h3>
            <p>Telemóveis</p>
        </div>

        <div class="service">
            <div class="symbol">🎧</div>
            <h3>Phone Accessories</h3>
            <p>Acessórios para Telemóveis</p>
        </div>

        <div class="service">
            <div class="symbol">🔧</div>
            <h3>Phone Repairs</h3>
            <p>Reparação de Telemóveis</p>
        </div>

        <div class="service">
            <div class="symbol">🔌</div>
            <h3>Electronic Accessories</h3>
            <p>Acessórios Electrónicos</p>
        </div>

        <div class="service">
            <div class="symbol">💻</div>
            <h3>Technology Products</h3>
            <p>Produtos de Tecnologia</p>
        </div>

    </div>

    <section class="contact">

        <h2>Contact ZUMA GSM</h2>

        <p>
            <strong>Phone / Telefone:</strong><br>
            <a href="tel:+2389366880">+238 936 6880</a><br>
            <a href="tel:+2385903883">+238 590 3883</a>
        </p>

        <p>
            <strong>WhatsApp:</strong><br>
            <a href="https://wa.me/2389366880">
                Chat with ZUMA GSM
            </a>
        </p>

        <p>
            <strong>Email:</strong><br>
            <a href="mailto:zumagsm@yahoo.com">zumagsm@yahoo.com</a>
        </p>

        <p>
            <strong>Location / Localização:</strong><br>
            Near Escola EPTARTES,<br>
            Avenida Padre Pimenta,<br>
            Fazenda, Praia, Cabo Verde.
        </p>

        <p>
            <strong>Business Hours / Horário:</strong><br>
            From 8:00 AM
        </p>

        <div class="actions">
            <a href="tel:+2389366880">CALL US</a>
            <a class="whatsapp" href="https://wa.me/2389366880">WHATSAPP</a>
            <a href="mailto:zumagsm@yahoo.com">EMAIL US</a>
            <a href="https://www.google.com/maps/search/?api=1&amp;query=Escola+EPTARTES+Fazenda+Praia+Cabo+Verde">
                FIND US
            </a>
        </div>

    </section>

</main>

<footer>
    ZUMA GSM<br>
    Your Trusted Mobile Technology Store<br>
    Obrigado pela visita! | Thank you for visiting!
</footer>

</body>
</html>
        """.trimIndent()

        return newFixedLengthResponse(
            Response.Status.OK,
            "text/html; charset=utf-8",
            html
        )
    }
}
