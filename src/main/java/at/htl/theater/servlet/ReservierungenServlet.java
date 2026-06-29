package at.htl.theater.servlet;

import at.htl.theater.dao.ReservierungDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/reservierungen")
public class ReservierungenServlet extends HttpServlet {
    private final ReservierungDAO reservierungDAO = new ReservierungDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            req.setAttribute("reservierungen", reservierungDAO.findAll());
            req.setAttribute("created", req.getParameter("created"));
            req.getRequestDispatcher("/WEB-INF/views/reservierungen.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException("Reservierungen konnten nicht geladen werden", e);
        }
    }
}
