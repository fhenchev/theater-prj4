package at.htl.theater.dao;

import at.htl.theater.db.DB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Map;

public class StatistikDAO {
    public Map<String, Integer> getCounts() throws SQLException {
        Map<String, Integer> counts = new LinkedHashMap<>();
        counts.put("Auffuehrungen", count("auffuehrung"));
        counts.put("Besucher", count("besucher"));
        counts.put("Reservierungen", count("reservierung"));
        counts.put("Entlehnungen", count("entleiht"));
        return counts;
    }

    private int count(String table) throws SQLException {
        String sql = "SELECT COUNT(*) FROM " + table;
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            rs.next();
            return rs.getInt(1);
        }
    }
}
