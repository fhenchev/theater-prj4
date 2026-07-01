package at.htl.theater.servlet;

import at.htl.theater.dao.EntlehnungDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

@WebServlet("/entleihen")
public class EntleihenServlet extends HttpServlet {
    private final EntlehnungDAO entlehnungDAO = new EntlehnungDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            req.setAttribute("rollenbuecher", entlehnungDAO.findAvailableRollenbuecher());
            req.setAttribute("angestellte", entlehnungDAO.findEntlehnBerechtigte());
            req.setAttribute("entlehnungen", entlehnungDAO.findAll());
            req.setAttribute("created", req.getParameter("created"));
            req.getRequestDispatcher("/WEB-INF/views/entleihen.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException("Entleihdaten konnten nicht geladen werden", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String inventarnummerText = req.getParameter("inventarnummer");
        String angestelltennummerText = req.getParameter("angestelltennummer");
        try {
            int inventarnummer = Integer.parseInt(inventarnummerText);
            int angestelltennummer = Integer.parseInt(angestelltennummerText);
            entlehnungDAO.create(inventarnummer, angestelltennummer);
            resp.sendRedirect(req.getContextPath() + "/entleihen?created=1");
        } catch (NumberFormatException e) {
            req.setAttribute("error", "Bitte Rollenbuch und Angestellten auswaehlen.");
            doGet(req, resp);
        } catch (SQLIntegrityConstraintViolationException e) {
            req.setAttribute("error", "Diese Entlehnung verletzt eine Datenbankregel. Wahrscheinlich ist das Rollenbuch bereits entliehen.");
            doGet(req, resp);
        } catch (SQLException e) {
            req.setAttribute("error", "Entlehnung konnte nicht gespeichert werden: " + e.getMessage());
            doGet(req, resp);
        }
    }
}
