package at.htl.theater.servlet;

import at.htl.theater.dao.PersonDAO;
import at.htl.theater.model.Person;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/personen")
public class PersonServlet extends HttpServlet {

    private final PersonDAO personDAO = new PersonDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            List<Person> personen = personDAO.findAll();

            request.setAttribute("personen", personen);

            request.getRequestDispatcher("/WEB-INF/views/personen.jsp")
                    .forward(request, response);

        } catch (Exception e) {
            throw new ServletException("Fehler beim Laden der Personen", e);
        }
    }
}