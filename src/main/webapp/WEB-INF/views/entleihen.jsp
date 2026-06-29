<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="at.htl.theater.model.Rollenbuch" %>
<%@ page import="at.htl.theater.model.Angestellter" %>
<%@ page import="at.htl.theater.model.Entlehnung" %>
<!doctype html>
<html lang="de">
<head>
    <meta charset="UTF-8">
    <title>Rollenbuch entleihen</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/style.css">
</head>
<body>
<header>
    <h1>Rollenbuch entleihen</h1>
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
        <% if (request.getAttribute("created") != null) { %>
            <p class="success">Entlehnung wurde gespeichert.</p>
        <% } %>
        <% if (request.getAttribute("error") != null) { %>
            <p class="error"><%= request.getAttribute("error") %></p>
        <% } %>
        <form method="post" action="${pageContext.request.contextPath}/entleihen">
            <label for="inventarnummer">Freies Rollenbuch</label>
            <select id="inventarnummer" name="inventarnummer" required>
                <option value="">-- bitte auswählen --</option>
                <%
                    List<Rollenbuch> rollenbuecher = (List<Rollenbuch>) request.getAttribute("rollenbuecher");
                    for (Rollenbuch r : rollenbuecher) {
                %>
                <option value="<%= r.getInventarnummer() %>"><%= r.getAnzeigeName() %></option>
                <%
                    }
                %>
            </select>

            <label for="angestelltennummer">Künstler oder Bühnenarbeiter</label>
            <select id="angestelltennummer" name="angestelltennummer" required>
                <option value="">-- bitte auswählen --</option>
                <%
                    List<Angestellter> angestellte = (List<Angestellter>) request.getAttribute("angestellte");
                    for (Angestellter a : angestellte) {
                %>
                <option value="<%= a.getAngestelltennummer() %>"><%= a.getAnzeigeName() %></option>
                <%
                    }
                %>
            </select>
            <p><button type="submit">Entlehnung speichern</button></p>
        </form>
    </div>

    <div class="card">
        <h2>Aktuelle Entlehnungen</h2>
        <table>
            <thead>
            <tr>
                <th>Inventarnummer</th>
                <th>Theaterstück</th>
                <th>Angestellter</th>
                <th>Ausgeliehen am</th>
            </tr>
            </thead>
            <tbody>
            <%
                List<Entlehnung> entlehnungen = (List<Entlehnung>) request.getAttribute("entlehnungen");
                for (Entlehnung e : entlehnungen) {
            %>
            <tr>
                <td><%= e.getInventarnummer() %></td>
                <td><%= e.getTheaterstueckName() %></td>
                <td><%= e.getAngestellterName() %> (#<%= e.getAngestelltennummer() %>)</td>
                <td><%= e.getAusgeliehenAm() %></td>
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
