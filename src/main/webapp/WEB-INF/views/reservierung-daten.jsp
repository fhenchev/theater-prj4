<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="at.htl.theater.model.Besucher" %>
<%@ page import="at.htl.theater.model.ReservierungDraft" %>
<!doctype html>
<html lang="de">
<head>
    <meta charset="UTF-8">
    <title>Reservierungsdaten</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/style.css">
</head>
<body>
<header>
    <h1>Reservierung Schritt 2</h1>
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
            List<String> belegteSitze = (List<String>) request.getAttribute("belegteSitze");
        %>
        <p><strong>Aus Session:</strong> <%= draft.getTheaterstueckName() %>, <%= draft.getDatum() %>, <%= draft.getUhrzeit() %></p>
        <p>Bereits belegte Sitze: <%= belegteSitze.isEmpty() ? "keine" : String.join(", ", belegteSitze) %></p>

        <% if (request.getAttribute("error") != null) { %>
            <p class="error"><%= request.getAttribute("error") %></p>
        <% } %>

        <form method="post" action="${pageContext.request.contextPath}/reservierung/daten">
            <label for="besucherId">Besucher auswählen</label>
            <select id="besucherId" name="besucherId" required>
                <option value="">-- bitte auswählen --</option>
                <%
                    List<Besucher> besucher = (List<Besucher>) request.getAttribute("besucher");
                    for (Besucher b : besucher) {
                %>
                <option value="<%= b.getKundennummer() %>">
                    <%= b.getAnzeigeName() %>, Lieblingskünstler: <%= b.getLieblingskuenstler() %>
                </option>
                <%
                    }
                %>
            </select>

            <label for="sitzplatz">Sitzplatz</label>
            <input id="sitzplatz" name="sitzplatz" placeholder="z.B. A2" maxlength="20" required>

            <p><button type="submit">Weiter zur Prüfung</button></p>
        </form>
    </div>
</main>
</body>
</html>
