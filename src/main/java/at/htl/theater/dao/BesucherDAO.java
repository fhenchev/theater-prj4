package at.htl.theater.dao;

import at.htl.theater.db.DB;
import at.htl.theater.model.Besucher;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class BesucherDAO {
    public List<Besucher> findAll() throws SQLException {
        String sql = """
                SELECT b.kundennummer, p.vorname, p.nachname, k.kuenstlername AS lieblingskuenstler
                FROM besucher b
                JOIN person p
                  ON p.svnr_zahl = b.svnr_zahl
                 AND p.geburtsdatum = b.geburtsdatum
                JOIN kuenstler k
                  ON k.angestelltennummer = b.lieblingskuenstler_nr
                ORDER BY p.nachname, p.vorname
                """;

        List<Besucher> result = new ArrayList<>();
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                result.add(map(rs));
            }
        }
        return result;
    }

    public Optional<Besucher> findById(int id) throws SQLException {
        String sql = """
                SELECT b.kundennummer, p.vorname, p.nachname, k.kuenstlername AS lieblingskuenstler
                FROM besucher b
                JOIN person p
                  ON p.svnr_zahl = b.svnr_zahl
                 AND p.geburtsdatum = b.geburtsdatum
                JOIN kuenstler k
                  ON k.angestelltennummer = b.lieblingskuenstler_nr
                WHERE b.kundennummer = ?
                """;

        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(map(rs));
                }
            }
        }
        return Optional.empty();
    }

    private Besucher map(ResultSet rs) throws SQLException {
        return new Besucher(
                rs.getInt("kundennummer"),
                rs.getString("vorname"),
                rs.getString("nachname"),
                rs.getString("lieblingskuenstler")
        );
    }
}
