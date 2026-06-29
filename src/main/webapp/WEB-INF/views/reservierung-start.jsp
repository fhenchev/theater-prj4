<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="at.htl.theater.model.Auffuehrung" %>
<!doctype html>
<html lang="de">
<head>
    <meta charset="UTF-8">
    <title>Reservierung starten</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/style.css">
</head>
<body>
<header>
    <h1>Reservierung Schritt 1</h1>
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
        <% if (request.getAttribute("error") != null) { %>
            <p class="error"><%= request.getAttribute("error") %></p>
        <% } %>
        <form method="post" action="${pageContext.request.contextPath}/reservierung/start">
            <label for="auffuehrungKey">Aufführung auswählen</label>
            <select id="auffuehrungKey" name="auffuehrungKey" required>
                <option value="">-- bitte auswählen --</option>
                <%
                    List<Auffuehrung> auffuehrungen = (List<Auffuehrung>) request.getAttribute("auffuehrungen");
                    for (Auffuehrung a : auffuehrungen) {
                %>
                <option value="<%= a.getKey() %>">
                    <%= a.getDatum() %> <%= a.getUhrzeit() %> - <%= a.getTheaterstueckName() %>
                </option>
                <%
                    }
                %>
            </select>
            <p><button type="submit">Weiter zu Besucher und Sitzplatz</button></p>
        </form>
    </div>
</main>
</body>
</html>
