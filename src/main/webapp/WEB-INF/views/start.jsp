<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.Map" %>
<!doctype html>
<html lang="de">
<head>
    <meta charset="UTF-8">
    <title>Theater PRJ4</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/style.css">
</head>
<body>
<header>
    <h1>Theater PRJ4</h1>
    <nav>
        <nav>
            <a href="${pageContext.request.contextPath}/start">Start</a>
            <a href="${pageContext.request.contextPath}/auffuehrungen">Auffuehrungen</a>
            <a href="${pageContext.request.contextPath}/personen">Personen</a>
            <a href="${pageContext.request.contextPath}/reservierung/start">Reservierung starten</a>
            <a href="${pageContext.request.contextPath}/reservierungen">Reservierungen</a>
            <a href="${pageContext.request.contextPath}/entleihen">Rollenbuch entleihen</a>
        </nav>
    </nav>
</header>
<main>
    <div class="card">
        <h2>Dashboard</h2>
        <p>Diese Seite liest aktuelle Zahlen direkt aus der MySQL-Datenbank.</p>
        <div class="grid">
            <%
                Map<String, Integer> counts = (Map<String, Integer>) request.getAttribute("counts");
                for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            %>
            <div class="card">
                <div><%= entry.getKey() %></div>
                <div class="stat"><%= entry.getValue() %></div>
            </div>
            <%
                }
            %>
        </div>
    </div>

    <div class="card">
        <h2>Vorführbarer Ablauf mit Session</h2>
        <ol>
            <li>Aufführung auswählen.</li>
            <li>Besucher und Sitzplatz eingeben.</li>
            <li>Reservierung prüfen und speichern.</li>
        </ol>
        <p>Die Auswahl aus Schritt 1 bleibt bis Schritt 3 in der HTTP-Session erhalten.</p>
    </div>
</main>
</body>
</html>
