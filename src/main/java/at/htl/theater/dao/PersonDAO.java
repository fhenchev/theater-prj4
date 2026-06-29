package at.htl.theater.dao;

import at.htl.theater.db.DB;
import at.htl.theater.model.Person;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class PersonDAO {

    public List<Person> findAll() throws Exception {
        List<Person> personen = new ArrayList<>();

        String sql = """
                SELECT
                    p.svnr_zahl,
                    p.geburtsdatum,
                    p.vorname,
                    p.nachname,
                    p.strasse,
                    p.hausnummer,
                    p.plz,
                    o.ort,

                    COALESCE(
                        GROUP_CONCAT(DISTINCT t.telefonnummer ORDER BY t.telefonnummer SEPARATOR ', '),
                        '-'
                    ) AS telefonnummern,

                    b.kundennummer,
                    a.angestelltennummer,

                    CONCAT_WS(', ',
                        IF(b.kundennummer IS NOT NULL, 'Besucher', NULL),
                        IF(a.angestelltennummer IS NOT NULL, 'Angestellter', NULL),
                        IF(k.angestelltennummer IS NOT NULL, 'Kuenstler', NULL),
                        IF(ba.angestelltennummer IS NOT NULL, 'Buehnenarbeiter', NULL)
                    ) AS rollen,

                    k.kuenstlername,
                    k.einstellungsdatum,

                    lk.kuenstlername AS lieblingskuenstler

                FROM person p
                JOIN ort o
                    ON p.plz = o.plz

                LEFT JOIN telefonnummer t
                    ON p.svnr_zahl = t.svnr_zahl
                   AND p.geburtsdatum = t.geburtsdatum

                LEFT JOIN besucher b
                    ON p.svnr_zahl = b.svnr_zahl
                   AND p.geburtsdatum = b.geburtsdatum

                LEFT JOIN angestellter a
                    ON p.svnr_zahl = a.svnr_zahl
                   AND p.geburtsdatum = a.geburtsdatum

                LEFT JOIN kuenstler k
                    ON a.angestelltennummer = k.angestelltennummer

                LEFT JOIN buehnenarbeiter ba
                    ON a.angestelltennummer = ba.angestelltennummer

                LEFT JOIN kuenstler lk
                    ON b.lieblingskuenstler_nr = lk.angestelltennummer

                GROUP BY
                    p.svnr_zahl,
                    p.geburtsdatum,
                    p.vorname,
                    p.nachname,
                    p.strasse,
                    p.hausnummer,
                    p.plz,
                    o.ort,
                    b.kundennummer,
                    a.angestelltennummer,
                    k.angestelltennummer,
                    k.kuenstlername,
                    k.einstellungsdatum,
                    ba.angestelltennummer,
                    lk.kuenstlername

                ORDER BY p.nachname, p.vorname
                """;

        try (
                Connection connection = DB.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery()
        ) {
            while (resultSet.next()) {
                Person person = new Person(
                        resultSet.getString("svnr_zahl"),
                        resultSet.getString("geburtsdatum"),
                        resultSet.getString("vorname"),
                        resultSet.getString("nachname"),
                        resultSet.getString("strasse"),
                        resultSet.getString("hausnummer"),
                        resultSet.getInt("plz"),
                        resultSet.getString("ort"),
                        resultSet.getString("telefonnummern"),
                        (Integer) resultSet.getObject("kundennummer"),
                        (Integer) resultSet.getObject("angestelltennummer"),
                        resultSet.getString("rollen"),
                        resultSet.getString("kuenstlername"),
                        resultSet.getString("einstellungsdatum"),
                        resultSet.getString("lieblingskuenstler")
                );

                personen.add(person);
            }
        }

        return personen;
    }
}