package com.academy.web;

import com.academy.dao.StudentDAO;
import com.academy.model.AcademyStudent;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

@WebServlet("/student-form")
public class StudentFormServlet extends HttpServlet {
    private static final Logger LOGGER = Logger.getLogger(StudentFormServlet.class.getName());
    private final StudentDAO studentDAO = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int studentId;
        try {
            studentId = Integer.parseInt(request.getParameter("id"));
            if (studentId < 1) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "A valid student ID is required.");
                return;
            }
        } catch (NumberFormatException | NullPointerException exception) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "A valid student ID is required.");
            return;
        }

        try {
            AcademyStudent student = studentDAO.findById(studentId);
            if (student == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "Student not found.");
                return;
            }
            request.setAttribute("studentId", student.getStudentId());
            request.setAttribute("fullName", student.getFullName());
            request.setAttribute("email", student.getEmail());
            request.setAttribute("age", student.getAge());
            request.setAttribute("course", student.getCourse());
            request.getRequestDispatcher("/student-form.jsp").forward(request, response);
        } catch (SQLException exception) {
            LOGGER.log(Level.SEVERE, "Unable to load student for editing", exception);
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "We could not load this student right now.");
        }
    }
}
