package at.htl.theater.dao;

import at.htl.theater.db.DB;
import at.htl.theater.model.Auffuehrung;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AuffuehrungDAO {
    public List<Auffuehrung> findAll() throws SQLException {
        String sql = """
                SELECT a.datum, a.uhrzeit, a.regisseur, a.budget, a.theaterstueck_name,
                       t.notwendige_buehnenarbeiter,
                       COALESCE(GROUP_CONCAT(k.kuenstlername ORDER BY k.kuenstlername SEPARATOR ', '), '') AS kuenstler
                FROM auffuehrung a
                JOIN theaterstueck t ON t.name = a.theaterstueck_name
                LEFT JOIN spielt_in si
                       ON si.auffuehrung_datum = a.datum
                      AND si.auffuehrung_uhrzeit = a.uhrzeit
                LEFT JOIN kuenstler k ON k.angestelltennummer = si.kuenstler_nr
                GROUP BY a.datum, a.uhrzeit, a.regisseur, a.budget, a.theaterstueck_name, t.notwendige_buehnenarbeiter
                ORDER BY a.datum, a.uhrzeit
                """;

        List<Auffuehrung> result = new ArrayList<>();
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                result.add(map(rs));
            }
        }
        return result;
    }

    public Optional<Auffuehrung> findByDateTime(LocalDate datum, LocalTime uhrzeit) throws SQLException {
        String sql = """
                SELECT a.datum, a.uhrzeit, a.regisseur, a.budget, a.theaterstueck_name,
                       t.notwendige_buehnenarbeiter,
                       COALESCE(GROUP_CONCAT(k.kuenstlername ORDER BY k.kuenstlername SEPARATOR ', '), '') AS kuenstler
                FROM auffuehrung a
                JOIN theaterstueck t ON t.name = a.theaterstueck_name
                LEFT JOIN spielt_in si
                       ON si.auffuehrung_datum = a.datum
                      AND si.auffuehrung_uhrzeit = a.uhrzeit
                LEFT JOIN kuenstler k ON k.angestelltennummer = si.kuenstler_nr
                WHERE a.datum = ? AND a.uhrzeit = ?
                GROUP BY a.datum, a.uhrzeit, a.regisseur, a.budget, a.theaterstueck_name, t.notwendige_buehnenarbeiter
                """;

        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(datum));
            ps.setTime(2, Time.valueOf(uhrzeit));
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(map(rs));
                }
            }
        }
        return Optional.empty();
    }

    private Auffuehrung map(ResultSet rs) throws SQLException {
        return new Auffuehrung(
                rs.getDate("datum").toLocalDate(),
                rs.getTime("uhrzeit").toLocalTime(),
                rs.getString("theaterstueck_name"),
                rs.getString("regisseur"),
                rs.getBigDecimal("budget"),
                rs.getInt("notwendige_buehnenarbeiter"),
                rs.getString("kuenstler")
        );
    }
}
