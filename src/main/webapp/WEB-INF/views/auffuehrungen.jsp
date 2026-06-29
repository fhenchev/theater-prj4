<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="at.htl.theater.model.Auffuehrung" %>
<!doctype html>
<html lang="de">
<head>
    <meta charset="UTF-8">
    <title>Auffuehrungen</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/style.css">
</head>
<body>
<header>
    <h1>Auffuehrungen</h1>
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
        <p>Dynamische Seite: SQL-Abfrage mit JOIN über Aufführung, Theaterstück und Künstler.</p>
        <table>
            <thead>
            <tr>
                <th>Datum</th>
                <th>Uhrzeit</th>
                <th>Theaterstück</th>
                <th>Regisseur</th>
                <th>Budget</th>
                <th>Bühnenarbeiter nötig</th>
                <th>Künstler</th>
            </tr>
            </thead>
            <tbody>
            <%
                List<Auffuehrung> auffuehrungen = (List<Auffuehrung>) request.getAttribute("auffuehrungen");
                for (Auffuehrung a : auffuehrungen) {
            %>
            <tr>
                <td><%= a.getDatum() %></td>
                <td><%= a.getUhrzeit() %></td>
                <td><%= a.getTheaterstueckName() %></td>
                <td><%= a.getRegisseur() %></td>
                <td><%= a.getBudget() %></td>
                <td><%= a.getNotwendigeBuehnenarbeiter() %></td>
                <td><%= a.getKuenstler() %></td>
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
