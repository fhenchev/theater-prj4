package at.htl.theater.servlet;

import at.htl.theater.dao.ReservierungDAO;
import at.htl.theater.model.ReservierungDraft;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.SQLException;

@WebServlet("/reservierung/pruefen")
public class ReservierungPruefenServlet extends HttpServlet {
    private final ReservierungDAO reservierungDAO = new ReservierungDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        ReservierungDraft draft = getDraft(req, resp);
        if (draft == null) {
            return;
        }
        req.setAttribute("draft", draft);
        req.getRequestDispatcher("/WEB-INF/views/reservierung-pruefen.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        ReservierungDraft draft = getDraft(req, resp);
        if (draft == null) {
            return;
        }

        try {
            int reservierungsnummer = reservierungDAO.create(draft);
            req.getSession().removeAttribute(ReservierungStartServlet.SESSION_DRAFT);
            resp.sendRedirect(req.getContextPath() + "/reservierungen?created=" + reservierungsnummer);
        } catch (SQLIntegrityConstraintViolationException e) {
            req.setAttribute("draft", draft);
            req.setAttribute("error", "Diese Reservierung verletzt eine Datenbankregel. Meistens ist der Sitzplatz fuer diese Auffuehrung schon belegt.");
            req.getRequestDispatcher("/WEB-INF/views/reservierung-pruefen.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException("Reservierung konnte nicht gespeichert werden", e);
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
