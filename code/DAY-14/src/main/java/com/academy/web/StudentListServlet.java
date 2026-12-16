package com.academy.web;

import com.academy.dao.StudentDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

@WebServlet("/students")
public class StudentListServlet extends HttpServlet {
    private static final Logger LOGGER = Logger.getLogger(StudentListServlet.class.getName());
    private final StudentDAO studentDAO = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String keyword = request.getParameter("keyword");
        keyword = keyword == null ? "" : keyword.trim();
        request.setAttribute("keyword", keyword);

        try {
            request.setAttribute("students",
                    keyword.isEmpty() ? studentDAO.findAll() : studentDAO.searchByNameOrCourse(keyword));
            if ("1".equals(request.getParameter("registered"))) {
                request.setAttribute("successMessage", "Student registered successfully.");
            } else if ("1".equals(request.getParameter("updated"))) {
                request.setAttribute("successMessage", "Student updated successfully.");
            } else if ("1".equals(request.getParameter("deleted"))) {
                request.setAttribute("successMessage", "Student deleted successfully.");
            }
            request.getRequestDispatcher("/students.jsp").forward(request, response);
        } catch (SQLException exception) {
            LOGGER.log(Level.SEVERE, "Unable to load student list", exception);
            request.setAttribute("errorMessage",
                    "We could not load the student list right now. Please check the database connection and try again.");
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            request.getRequestDispatcher("/students.jsp").forward(request, response);
        }
    }
}
