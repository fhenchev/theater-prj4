# Theater PRJ4 - Java, Tomcat, IntelliJ, MySQL

Dieses Projekt ist eine kleine Datenbank-Web-Applikation fuer PRJ4.

## Technik

- Java 17+
- Maven
- Tomcat 10.1 oder Tomcat 11
- Jakarta Servlet/JSP
- MySQL
- JDBC mit MySQL Connector/J

## Datenbank vorbereiten

In MySQL Workbench oder MySQL Shell als Admin/root ausfuehren:

```sql
source C:/pfad/zum/projekt/sql/01_schema.sql;
source C:/pfad/zum/projekt/sql/02_demo_data.sql;
```

Oder die Dateien in MySQL Workbench oeffnen und nacheinander ausfuehren.

Die Anwendung erwartet standardmaessig:

- Datenbank: `theater_prj4`
- Benutzer: `theater_user`
- Passwort: `theater_pw`

Aenderung moeglich in:

```text
src/main/java/at/htl/theater/db/DB.java
```

Alternativ ueber Umgebungsvariablen:

```text
THEATER_DB_URL
THEATER_DB_USER
THEATER_DB_PASSWORD
```

## In IntelliJ starten

1. `File > Open` und diesen Projektordner oeffnen.
2. Maven laden: `Maven > Reload All Maven Projects`.
3. `Run > Edit Configurations...`.
4. `+ > Tomcat Server > Local`.
5. Bei `Application server` deinen lokalen Tomcat auswaehlen.
6. Im Tab `Deployment` das Artefakt `theater-prj4:war exploded` hinzufuegen.
7. Application context setzen auf:

```text
/theater-prj4
```

8. Starten und im Browser oeffnen:

```text
http://localhost:8080/theater-prj4/
```

## Dynamische Seiten

- `/start` liest Statistiken aus der Datenbank.
- `/auffuehrungen` zeigt Auffuehrungen mit JOIN-Abfrage.
- `/reservierung/start` startet die Reservierung.
- `/reservierung/daten` liest Session-Daten und Besucher aus der DB.
- `/reservierung/pruefen` speichert eine Reservierung in der DB.
- `/reservierungen` liest alle Reservierungen aus der DB.
- `/entleihen` liest Rollenbuecher und speichert Entlehnungen.

## Session-Ablauf fuer die Vorfuehrung

1. HTTP Request/Response: `/reservierung/start` - Auffuehrung auswaehlen.
2. HTTP Request/Response: `/reservierung/daten` - Besucher und Sitzplatz eingeben.
3. HTTP Request/Response: `/reservierung/pruefen` - Daten aus Schritt 1 und 2 anzeigen.
4. HTTP Request/Response: POST `/reservierung/pruefen` - Reservierung speichern.

Wichtig: Die Daten aus Schritt 1 werden nicht in der Datenbank zwischengespeichert, sondern in der HTTP-Session.

## Ungueltige Daten testen

Die Datei `sql/03_invalid_tests.sql` enthaelt SQL-Befehle, die absichtlich fehlschlagen sollen, z.B. wegen Fremdschluesselverletzung oder doppelter Sitzplatzreservierung.
