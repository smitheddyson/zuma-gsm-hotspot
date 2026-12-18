package com.rextech.hotspot

import fi.iki.elonen.NanoHTTPD

class AdServer : NanoHTTPD("0.0.0.0", 8080) {

    override fun serve(session: IHTTPSession): Response {
        val html = """
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<meta name="theme-color" content="#101827">
<title>REX TECH | Electrical, Solar & Technology Solutions</title>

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
    padding: 35px 15px;
    background: linear-gradient(135deg,#101827,#063b65);
    border-bottom: 3px solid #eab308;
}

.logo {
    font-size: 42px;
    font-weight: 900;
    color: #fbbf24;
    letter-spacing: 2px;
}

.tagline {
    font-size: 17px;
    font-weight: bold;
    margin-top: 8px;
}

.slogan {
    color: #facc15;
    margin-top: 12px;
    font-style: italic;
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
    font-size: 30px;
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
}
</style>
</head>

<body>

<header>
    <div class="logo">REX TECH</div>
    <div class="tagline">Electrical • Solar • Technology Solutions</div>
    <div class="slogan">
        Powering a Smarter, Safer and More Connected Life
    </div>
</header>

<main>

    <h2>Our Professional Services</h2>

    <div class="services">

        <div class="service">
            <div class="symbol">⚡</div>
            <h3>Electrical Installation</h3>
            <p>Instalações Elétricas</p>
        </div>

        <div class="service">
            <div class="symbol">☀️</div>
            <h3>Solar Installation</h3>
            <p>Instalação de Sistemas Solares</p>
        </div>

        <div class="service">
            <div class="symbol">📱</div>
            <h3>Phone Repair</h3>
            <p>Reparação de Telemóveis</p>
        </div>

        <div class="service">
            <div class="symbol">📹</div>
            <h3>CCTV Camera Installation</h3>
            <p>Instalação de Câmaras de Segurança</p>
        </div>

        <div class="service">
            <div class="symbol">🌐</div>
            <h3>Website Development</h3>
            <p>Desenvolvimento de Websites</p>
        </div>

    </div>

    <section class="contact">
        <h2>Contact REX TECH</h2>

        <p>
            <strong>Phone / Cabo Verde:</strong><br>
            <a href="tel:+2385231642">+238 5231642</a>
        </p>

        <p>
            <strong>International WhatsApp:</strong><br>
            <a href="https://wa.me/19376262488">
                +1 937 626 2488
            </a>
        </p>

        <p>
            <strong>Email:</strong><br>
            <a href="mailto:rexb58917@gmail.com">
                rexb58917@gmail.com
            </a>
        </p>

        <p>
            <strong>Location:</strong><br>
            Praia, Cabo Verde
        </p>

        <div class="actions">
            <a href="tel:+2385231642">CALL US</a>
            <a class="whatsapp"
               href="https://wa.me/19376262488">WHATSAPP</a>
            <a href="mailto:rexb58917@gmail.com">EMAIL US</a>
            <a href="https://www.google.com/maps/search/?api=1&query=Praia+Cabo+Verde">
                FIND US
            </a>
        </div>
    </section>

</main>

<footer>
    REX TECH<br>
    Innovative Solutions. Reliable Service.<br>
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
