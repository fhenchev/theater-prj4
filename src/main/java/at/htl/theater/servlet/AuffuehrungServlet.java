package at.htl.theater.servlet;

import at.htl.theater.dao.AuffuehrungDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/auffuehrungen")
public class AuffuehrungServlet extends HttpServlet {
    private final AuffuehrungDAO auffuehrungDAO = new AuffuehrungDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            req.setAttribute("auffuehrungen", auffuehrungDAO.findAll());
            req.getRequestDispatcher("/WEB-INF/views/auffuehrungen.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException("Auffuehrungen konnten nicht geladen werden", e);
        }
    }
}
