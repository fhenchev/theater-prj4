package at.htl.theater.servlet;

import at.htl.theater.dao.AuffuehrungDAO;
import at.htl.theater.model.Auffuehrung;
import at.htl.theater.model.ReservierungDraft;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;

@WebServlet("/reservierung/start")
public class ReservierungStartServlet extends HttpServlet {
    public static final String SESSION_DRAFT = "reservierungDraft";

    private final AuffuehrungDAO auffuehrungDAO = new AuffuehrungDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            req.setAttribute("auffuehrungen", auffuehrungDAO.findAll());
            req.getRequestDispatcher("/WEB-INF/views/reservierung-start.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException("Auffuehrungen konnten nicht geladen werden", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String key = req.getParameter("auffuehrungKey");
        if (key == null || !key.contains("|")) {
            req.setAttribute("error", "Bitte eine Auffuehrung auswaehlen.");
            doGet(req, resp);
            return;
        }

        String[] parts = key.split("\\|");
        LocalDate datum = LocalDate.parse(parts[0]);
        LocalTime uhrzeit = LocalTime.parse(parts[1]);

        try {
            Auffuehrung auffuehrung = auffuehrungDAO.findByDateTime(datum, uhrzeit)
                    .orElseThrow(() -> new ServletException("Auffuehrung wurde nicht gefunden."));
            ReservierungDraft draft = new ReservierungDraft(datum, uhrzeit, auffuehrung.getTheaterstueckName());
            req.getSession(true).setAttribute(SESSION_DRAFT, draft);
            resp.sendRedirect(req.getContextPath() + "/reservierung/daten");
        } catch (SQLException e) {
            throw new ServletException("Auffuehrung konnte nicht gelesen werden", e);
        }
    }
}
