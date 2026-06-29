<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="at.htl.theater.model.ReservierungDraft" %>
<!doctype html>
<html lang="de">
<head>
    <meta charset="UTF-8">
    <title>Reservierung prüfen</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/style.css">
</head>
<body>
<header>
    <h1>Reservierung Schritt 3</h1>
    <nav>
        <a href="${pageContext.request.contextPath}/start">Start</a>
        <a href="${pageContext.request.contextPath}/auffuehrungen">Auffuehrungen</a>
        <a href="${pageContext.request.contextPath}/personen">Personen</a>
        <a href="${pageContext.request.contextPath}/reservierung/start">Reservierung starten</a>
        <a href="${pageContext.request.contextPath}/reservierungen">Reservierungen</a>
        <a href="${pageContext.request.contextPath}/entleihen">Rollenbuch entleihen</a>
    </nav>
</header>
<main>
    <div class="card">
        <%
            ReservierungDraft draft = (ReservierungDraft) request.getAttribute("draft");
        %>
        <% if (request.getAttribute("error") != null) { %>
            <p class="error"><%= request.getAttribute("error") %></p>
        <% } %>

        <h2>Bitte prüfen</h2>
        <table>
            <tr><th>Theaterstück</th><td><%= draft.getTheaterstueckName() %></td></tr>
            <tr><th>Datum</th><td><%= draft.getDatum() %></td></tr>
            <tr><th>Uhrzeit</th><td><%= draft.getUhrzeit() %></td></tr>
            <tr><th>Besucher</th><td><%= draft.getBesucherName() %> (#<%= draft.getBesucherId() %>)</td></tr>
            <tr><th>Sitzplatz</th><td><%= draft.getSitzplatz() %></td></tr>
        </table>

        <form method="post" action="${pageContext.request.contextPath}/reservierung/pruefen">
            <p><button type="submit">Reservierung in DB speichern</button></p>
        </form>
        <p><a href="${pageContext.request.contextPath}/reservierung/daten">Zurück und korrigieren</a></p>
    </div>
</main>
</body>
</html>
