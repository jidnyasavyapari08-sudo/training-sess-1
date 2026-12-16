package com.academy.web;

import com.academy.dao.StudentDAO;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

@WebServlet("/student-delete")
public class StudentDeleteServlet extends HttpServlet {
    private static final Logger LOGGER = Logger.getLogger(StudentDeleteServlet.class.getName());
    private final StudentDAO studentDAO = new StudentDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        int studentId;
        try {
            studentId = Integer.parseInt(request.getParameter("studentId"));
            if (studentId < 1) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "A valid student ID is required.");
                return;
            }
        } catch (NumberFormatException | NullPointerException exception) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "A valid student ID is required.");
            return;
        }

        try {
            if (!studentDAO.delete(studentId)) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "Student not found.");
                return;
            }
            response.sendRedirect(request.getContextPath() + "/students?deleted=1");
        } catch (SQLException exception) {
            LOGGER.log(Level.SEVERE, "Unable to delete student", exception);
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "We could not delete this student right now.");
        }
    }
}
