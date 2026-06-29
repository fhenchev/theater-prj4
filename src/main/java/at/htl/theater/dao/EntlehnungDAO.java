package at.htl.theater.dao;

import at.htl.theater.db.DB;
import at.htl.theater.model.Angestellter;
import at.htl.theater.model.Entlehnung;
import at.htl.theater.model.Rollenbuch;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EntlehnungDAO {
    public List<Rollenbuch> findAvailableRollenbuecher() throws SQLException {
        String sql = """
                SELECT r.inventarnummer, r.isbn, rt.theaterstueck_name, rt.autor
                FROM rollenbuch r
                JOIN rollenbuchtyp rt ON rt.isbn = r.isbn
                LEFT JOIN entleiht e ON e.inventarnummer = r.inventarnummer
                WHERE e.inventarnummer IS NULL
                ORDER BY r.inventarnummer
                """;
        List<Rollenbuch> result = new ArrayList<>();
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                result.add(new Rollenbuch(
                        rs.getInt("inventarnummer"),
                        rs.getString("isbn"),
                        rs.getString("theaterstueck_name"),
                        rs.getString("autor")
                ));
            }
        }
        return result;
    }

    public List<Angestellter> findEntlehnBerechtigte() throws SQLException {
        String sql = """
                SELECT a.angestelltennummer,
                       CONCAT(p.vorname, ' ', p.nachname) AS name,
                       'Kuenstler' AS typ
                FROM angestellter a
                JOIN person p
                  ON p.svnr_zahl = a.svnr_zahl
                 AND p.geburtsdatum = a.geburtsdatum
                JOIN kuenstler k ON k.angestelltennummer = a.angestelltennummer
                UNION
                SELECT a.angestelltennummer,
                       CONCAT(p.vorname, ' ', p.nachname) AS name,
                       'Buehnenarbeiter' AS typ
                FROM angestellter a
                JOIN person p
                  ON p.svnr_zahl = a.svnr_zahl
                 AND p.geburtsdatum = a.geburtsdatum
                JOIN buehnenarbeiter b ON b.angestelltennummer = a.angestelltennummer
                ORDER BY name
                """;
        List<Angestellter> result = new ArrayList<>();
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                result.add(new Angestellter(
                        rs.getInt("angestelltennummer"),
                        rs.getString("name"),
                        rs.getString("typ")
                ));
            }
        }
        return result;
    }

    public List<Entlehnung> findAll() throws SQLException {
        String sql = """
                SELECT e.inventarnummer, rt.theaterstueck_name, e.angestelltennummer,
                       CONCAT(p.vorname, ' ', p.nachname) AS angestellter_name,
                       e.ausgeliehen_am
                FROM entleiht e
                JOIN rollenbuch r ON r.inventarnummer = e.inventarnummer
                JOIN rollenbuchtyp rt ON rt.isbn = r.isbn
                JOIN angestellter a ON a.angestelltennummer = e.angestelltennummer
                JOIN person p
                  ON p.svnr_zahl = a.svnr_zahl
                 AND p.geburtsdatum = a.geburtsdatum
                ORDER BY e.ausgeliehen_am DESC, e.inventarnummer
                """;
        List<Entlehnung> result = new ArrayList<>();
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                result.add(new Entlehnung(
                        rs.getInt("inventarnummer"),
                        rs.getString("theaterstueck_name"),
                        rs.getInt("angestelltennummer"),
                        rs.getString("angestellter_name"),
                        rs.getDate("ausgeliehen_am").toLocalDate()
                ));
            }
        }
        return result;
    }

    public void create(int inventarnummer, int angestelltennummer) throws SQLException {
        String sql = """
                INSERT INTO entleiht (inventarnummer, angestelltennummer, ausgeliehen_am)
                VALUES (?, ?, CURRENT_DATE)
                """;
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, inventarnummer);
            ps.setInt(2, angestelltennummer);
            ps.executeUpdate();
        }
    }
}
