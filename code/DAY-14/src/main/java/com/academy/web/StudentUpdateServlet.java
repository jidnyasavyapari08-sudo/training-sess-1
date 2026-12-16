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

@WebServlet("/student-update")
public class StudentUpdateServlet extends HttpServlet {
    private static final Logger LOGGER = Logger.getLogger(StudentUpdateServlet.class.getName());
    private final StudentDAO studentDAO = new StudentDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String idValue = value(request, "studentId");
        int studentId;
        try {
            studentId = Integer.parseInt(idValue);
            if (studentId < 1) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "A valid student ID is required.");
                return;
            }
        } catch (NumberFormatException exception) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "A valid student ID is required.");
            return;
        }

        String fullName = value(request, "fullName");
        String email = value(request, "email");
        String ageValue = value(request, "age");
        String course = value(request, "course");
        setFormValues(request, studentId, fullName, email, ageValue, course);

        String validationError = StudentFormValidator.validate(fullName, email, ageValue, course);
        if (validationError != null) {
            showFormError(request, response, validationError, HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        try {
            if (!studentDAO.update(studentId, fullName, email, Integer.parseInt(ageValue), course)) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "Student not found.");
                return;
            }
            response.sendRedirect(request.getContextPath() + "/students?updated=1");
        } catch (SQLException exception) {
            LOGGER.log(Level.SEVERE, "Unable to update student", exception);
            boolean duplicateEmail = exception.getErrorCode() == 1062;
            String message = duplicateEmail
                    ? "That email address is already used by another student."
                    : "We could not update this student right now. Please try again later.";
            showFormError(request, response, message,
                    duplicateEmail ? HttpServletResponse.SC_CONFLICT : HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }

    private static String value(HttpServletRequest request, String parameter) {
        String value = request.getParameter(parameter);
        return value == null ? "" : value.trim();
    }

    private static void setFormValues(HttpServletRequest request, int studentId, String fullName,
                                      String email, String age, String course) {
        request.setAttribute("studentId", studentId);
        request.setAttribute("fullName", fullName);
        request.setAttribute("email", email);
        request.setAttribute("age", age);
        request.setAttribute("course", course);
    }

    private void showFormError(HttpServletRequest request, HttpServletResponse response, String message, int status)
            throws ServletException, IOException {
        request.setAttribute("errorMessage", message);
        response.setStatus(status);
        request.getRequestDispatcher("/student-form.jsp").forward(request, response);
    }
}
