package at.htl.theater.servlet;

import at.htl.theater.dao.BesucherDAO;
import at.htl.theater.dao.ReservierungDAO;
import at.htl.theater.model.Besucher;
import at.htl.theater.model.ReservierungDraft;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/reservierung/daten")
public class ReservierungDatenServlet extends HttpServlet {
    private final BesucherDAO besucherDAO = new BesucherDAO();
    private final ReservierungDAO reservierungDAO = new ReservierungDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        ReservierungDraft draft = getDraft(req, resp);
        if (draft == null) {
            return;
        }

        try {
            req.setAttribute("draft", draft);
            req.setAttribute("besucher", besucherDAO.findAll());
            req.setAttribute("belegteSitze", reservierungDAO.findTakenSeats(draft.getDatum(), draft.getUhrzeit()));
            req.getRequestDispatcher("/WEB-INF/views/reservierung-daten.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException("Reservierungsdaten konnten nicht geladen werden", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        ReservierungDraft draft = getDraft(req, resp);
        if (draft == null) {
            return;
        }

        String sitzplatz = req.getParameter("sitzplatz");
        String besucherIdText = req.getParameter("besucherId");
        if (sitzplatz == null || sitzplatz.isBlank() || besucherIdText == null || besucherIdText.isBlank()) {
            req.setAttribute("error", "Bitte Besucher und Sitzplatz angeben.");
            doGet(req, resp);
            return;
        }

        try {
            int besucherId = Integer.parseInt(besucherIdText);
            Besucher besucher = besucherDAO.findById(besucherId)
                    .orElseThrow(() -> new ServletException("Besucher wurde nicht gefunden."));
            draft.setBesucherId(besucherId);
            draft.setBesucherName(besucher.getVorname() + " " + besucher.getNachname());
            draft.setSitzplatz(sitzplatz.trim().toUpperCase());
            req.getSession(true).setAttribute(ReservierungStartServlet.SESSION_DRAFT, draft);
            resp.sendRedirect(req.getContextPath() + "/reservierung/pruefen");
        } catch (NumberFormatException e) {
            req.setAttribute("error", "Ungueltige Besuchernummer.");
            doGet(req, resp);
        } catch (SQLException e) {
            throw new ServletException("Besucher konnte nicht gelesen werden", e);
        }
    }

    private ReservierungDraft getDraft(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession session = req.getSession(false);
        ReservierungDraft draft = session == null ? null : (ReservierungDraft) session.getAttribute(ReservierungStartServlet.SESSION_DRAFT);
        if (draft == null) {
            resp.sendRedirect(req.getContextPath() + "/reservierung/start");
        }
        return draft;
    }
}
