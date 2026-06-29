package at.htl.theater.servlet;

import at.htl.theater.dao.StatistikDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/start")
public class HomeServlet extends HttpServlet {
    private final StatistikDAO statistikDAO = new StatistikDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            req.setAttribute("counts", statistikDAO.getCounts());
            req.getRequestDispatcher("/WEB-INF/views/start.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException("Datenbankfehler auf der Startseite", e);
        }
    }
}
