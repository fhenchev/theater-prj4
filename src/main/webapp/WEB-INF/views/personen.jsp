<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Personen - Theater PRJ4</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 30px;
        }

        nav a {
            margin-right: 15px;
        }

        table {
            border-collapse: collapse;
            width: 100%;
            margin-top: 20px;
            font-size: 14px;
        }

        th, td {
            border: 1px solid #cccccc;
            padding: 8px;
            text-align: left;
            vertical-align: top;
        }

        th {
            background-color: #eeeeee;
        }

        .small {
            color: #666666;
            font-size: 12px;
        }
    </style>
</head>
<body>

<h1>Personen, Telefonnummern und Rollen</h1>

<nav>
    <a href="${pageContext.request.contextPath}/start">Start</a>
    <a href="${pageContext.request.contextPath}/auffuehrungen">Aufführungen</a>
    <a href="${pageContext.request.contextPath}/personen">Personen</a>
    <a href="${pageContext.request.contextPath}/reservierung/start">Reservierung starten</a>
    <a href="${pageContext.request.contextPath}/reservierungen">Reservierungen</a>
    <a href="${pageContext.request.contextPath}/entleihen">Entleihen</a>
</nav>

<p>
    Diese Seite zeigt Daten aus mehreren Tabellen:
    <strong>person</strong>,
    <strong>ort</strong>,
    <strong>telefonnummer</strong>,
    <strong>besucher</strong>,
    <strong>angestellter</strong>,
    <strong>kuenstler</strong> und
    <strong>buehnenarbeiter</strong>.
</p>

<table>
    <thead>
    <tr>
        <th>SVNR</th>
        <th>Name</th>
        <th>Adresse</th>
        <th>Telefonnummern</th>
        <th>Rollen</th>
        <th>Künstlerdaten</th>
        <th>Lieblingskünstler</th>
    </tr>
    </thead>

    <tbody>
    <c:forEach var="person" items="${personen}">
        <tr>
            <td>
                    ${person.svnrZahl}<br>
                <span class="small">${person.geburtsdatum}</span>
            </td>

            <td>
                    ${person.vorname} ${person.nachname}
            </td>

            <td>
                    ${person.strasse} ${person.hausnummer}<br>
                    ${person.plz} ${person.ort}
            </td>

            <td>
                    ${person.telefonnummern}
            </td>

            <td>
                    ${person.rollen}<br>

                <c:if test="${person.kundennummer != null}">
                    <span class="small">Kundennummer: ${person.kundennummer}</span><br>
                </c:if>

                <c:if test="${person.angestelltennummer != null}">
                    <span class="small">Angestelltennummer: ${person.angestelltennummer}</span>
                </c:if>
            </td>

            <td>
                <c:choose>
                    <c:when test="${person.kuenstlername != null}">
                        Künstlername: ${person.kuenstlername}<br>
                        <span class="small">Einstellung: ${person.einstellungsdatum}</span>
                    </c:when>
                    <c:otherwise>
                        -
                    </c:otherwise>
                </c:choose>
            </td>

            <td>
                <c:choose>
                    <c:when test="${person.lieblingskuenstler != null}">
                        ${person.lieblingskuenstler}
                    </c:when>
                    <c:otherwise>
                        -
                    </c:otherwise>
                </c:choose>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>

</body>
</html>