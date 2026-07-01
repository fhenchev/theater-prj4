# Theater PRJ4

Java Webprojekt mit Jakarta Servlets/JSP, MySQL und Maven.

## Voraussetzungen

- JDK 17 oder neuer
- MySQL Server 8.0 oder neuer
- MySQL Workbench optional
- Apache Tomcat 10.1 oder 11
- IntelliJ IDEA

## Datenbank einrichten

In MySQL Workbench als Admin/root ausführen:

1. `sql/01_schema.sql`
2. `sql/02_demo_data.sql`
3. Optional einzeln testen: `sql/03_invalid_tests.sql`

Datenbank:

- DB: `theater_prj4`
- User: `theater_user`
- Passwort: `theater_pw`

## Starten

In IntelliJ als Maven WAR-Projekt öffnen und auf Tomcat deployen.

URL:

`http://localhost:8080/theater-prj4/start`

Wenn der Kontext in IntelliJ anders heißt, entsprechend anpassen.

## Wichtige Prüfungspunkte

- Zusammengesetzter Primärschlüssel bei `person`: `(svnr_zahl, geburtsdatum)`
- Mehrwertiges Attribut `telefonnummer` als eigene Tabelle
- Rekursive n:m-Beziehung: `aversion`
- Ternäre Beziehung: `kann_spielen`
- Trigger: Nur Künstler oder Bühnenarbeiter dürfen Rollenbücher entleihen
- Session: Reservierungsentwurf wird zwischen Schritt 1, 2 und 3 in der HTTP-Session gespeichert
