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

@WebServlet("/students/register")
public class StudentRegistrationServlet extends HttpServlet {
    private static final Logger LOGGER = Logger.getLogger(StudentRegistrationServlet.class.getName());
    private final StudentDAO studentDAO = new StudentDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String fullName = value(request, "fullName");
        String email = value(request, "email");
        String ageValue = value(request, "age");
        String course = value(request, "course");
        request.setAttribute("fullName", fullName);
        request.setAttribute("email", email);
        request.setAttribute("age", ageValue);
        request.setAttribute("course", course);

        String validationError = StudentFormValidator.validate(fullName, email, ageValue, course);
        if (validationError != null) {
            showFormError(request, response, validationError, HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        int age = Integer.parseInt(ageValue);
        try {
            studentDAO.insert(fullName, email, age, course);
            response.sendRedirect(request.getContextPath() + "/students?registered=1");
        } catch (SQLException exception) {
            LOGGER.log(Level.SEVERE, "Unable to save student registration", exception);
            boolean duplicate = exception.getSQLState() != null && exception.getSQLState().startsWith("23");
            String message = duplicate
                    ? "A student with that email address is already registered."
                    : "We could not save your registration right now. Please try again later.";
            showFormError(request, response, message,
                    duplicate ? HttpServletResponse.SC_CONFLICT : HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }

    private static String value(HttpServletRequest request, String parameter) {
        String value = request.getParameter(parameter);
        return value == null ? "" : value.trim();
    }

    private void showFormError(HttpServletRequest request, HttpServletResponse response, String message, int status)
            throws ServletException, IOException {
        request.setAttribute("errorMessage", message);
        response.setStatus(status);
        request.getRequestDispatcher("/register.jsp").forward(request, response);
    }
}
