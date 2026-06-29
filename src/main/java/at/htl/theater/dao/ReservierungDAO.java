package at.htl.theater.dao;

import at.htl.theater.db.DB;
import at.htl.theater.model.Reservierung;
import at.htl.theater.model.ReservierungDraft;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class ReservierungDAO {
    public List<Reservierung> findAll() throws SQLException {
        String sql = """
                SELECT r.reservierungsnummer, r.sitzplatz, r.besucher_id,
                       CONCAT(p.vorname, ' ', p.nachname) AS besucher_name,
                       r.datum, r.uhrzeit, a.theaterstueck_name
                FROM reservierung r
                JOIN besucher b ON b.kundennummer = r.besucher_id
                JOIN person p
                  ON p.svnr_zahl = b.svnr_zahl
                 AND p.geburtsdatum = b.geburtsdatum
                JOIN auffuehrung a
                  ON a.datum = r.datum
                 AND a.uhrzeit = r.uhrzeit
                ORDER BY r.datum, r.uhrzeit, r.sitzplatz
                """;

        List<Reservierung> result = new ArrayList<>();
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                result.add(map(rs));
            }
        }
        return result;
    }

    public List<String> findTakenSeats(LocalDate datum, LocalTime uhrzeit) throws SQLException {
        String sql = """
                SELECT sitzplatz
                FROM reservierung
                WHERE datum = ? AND uhrzeit = ?
                ORDER BY sitzplatz
                """;
        List<String> seats = new ArrayList<>();
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(datum));
            ps.setTime(2, Time.valueOf(uhrzeit));
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    seats.add(rs.getString("sitzplatz"));
                }
            }
        }
        return seats;
    }

    public int create(ReservierungDraft draft) throws SQLException {
        String sql = """
                INSERT INTO reservierung (sitzplatz, besucher_id, datum, uhrzeit)
                VALUES (?, ?, ?, ?)
                """;
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, draft.getSitzplatz());
            ps.setInt(2, draft.getBesucherId());
            ps.setDate(3, Date.valueOf(draft.getDatum()));
            ps.setTime(4, Time.valueOf(draft.getUhrzeit()));
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getInt(1);
                }
            }
        }
        return -1;
    }

    private Reservierung map(ResultSet rs) throws SQLException {
        return new Reservierung(
                rs.getInt("reservierungsnummer"),
                rs.getString("sitzplatz"),
                rs.getInt("besucher_id"),
                rs.getString("besucher_name"),
                rs.getDate("datum").toLocalDate(),
                rs.getTime("uhrzeit").toLocalTime(),
                rs.getString("theaterstueck_name")
        );
    }
}
