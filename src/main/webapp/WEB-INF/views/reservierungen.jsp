<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="at.htl.theater.model.Reservierung" %>
<!doctype html>
<html lang="de">
<head>
    <meta charset="UTF-8">
    <title>Reservierungen</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/style.css">
</head>
<body>
<header>
    <h1>Reservierungen</h1>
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
        <% if (request.getAttribute("created") != null && !String.valueOf(request.getAttribute("created")).isBlank()) { %>
            <p class="success">Reservierung wurde gespeichert. Reservierungsnummer: <%= request.getAttribute("created") %></p>
        <% } %>
        <table>
            <thead>
            <tr>
                <th>Reservierungsnummer</th>
                <th>Theaterstück</th>
                <th>Datum</th>
                <th>Uhrzeit</th>
                <th>Sitzplatz</th>
                <th>Besucher</th>
            </tr>
            </thead>
            <tbody>
            <%
                List<Reservierung> reservierungen = (List<Reservierung>) request.getAttribute("reservierungen");
                for (Reservierung r : reservierungen) {
            %>
            <tr>
                <td><%= r.getReservierungsnummer() %></td>
                <td><%= r.getTheaterstueckName() %></td>
                <td><%= r.getDatum() %></td>
                <td><%= r.getUhrzeit() %></td>
                <td><%= r.getSitzplatz() %></td>
                <td><%= r.getBesucherName() %> (#<%= r.getBesucherId() %>)</td>
            </tr>
            <%
                }
            %>
            </tbody>
        </table>
    </div>
</main>
</body>
</html>
