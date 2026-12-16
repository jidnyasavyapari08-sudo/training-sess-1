package com.academy.dao;

import com.academy.db.DBConnection;
import com.academy.model.AcademyStudent;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    public void insert(String fullName, String email, int age, String course) throws SQLException {
        String sql = "INSERT INTO students (full_name, email, age, course) VALUES (?, ?, ?, ?)";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, fullName);
            statement.setString(2, email);
            statement.setInt(3, age);
            statement.setString(4, course);

            if (statement.executeUpdate() != 1) {
                throw new SQLException("The student record was not inserted.");
            }
        }
    }

    public List<AcademyStudent> findAll() throws SQLException {
        String sql = "SELECT student_id, full_name, email, age, course FROM students ORDER BY student_id DESC";
        List<AcademyStudent> students = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                students.add(readStudent(results));
            }
        }
        return students;
    }

    public AcademyStudent findById(int studentId) throws SQLException {
        String sql = "SELECT student_id, full_name, email, age, course FROM students WHERE student_id = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, studentId);
            try (ResultSet results = statement.executeQuery()) {
                return results.next() ? readStudent(results) : null;
            }
        }
    }

    public List<AcademyStudent> searchByNameOrCourse(String keyword) throws SQLException {
        String sql = "SELECT student_id, full_name, email, age, course "
                + "FROM students WHERE full_name LIKE ? ESCAPE '!' OR course LIKE ? ESCAPE '!' "
                + "ORDER BY student_id DESC";
        String escapedKeyword = keyword.replace("!", "!!").replace("%", "!%").replace("_", "!_");
        String pattern = "%" + escapedKeyword + "%";
        List<AcademyStudent> students = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, pattern);
            statement.setString(2, pattern);
            try (ResultSet results = statement.executeQuery()) {
                while (results.next()) {
                    students.add(readStudent(results));
                }
            }
        }
        return students;
    }

    public boolean update(int studentId, String fullName, String email, int age, String course) throws SQLException {
        String sql = "UPDATE students SET full_name = ?, email = ?, age = ?, course = ? WHERE student_id = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, fullName);
            statement.setString(2, email);
            statement.setInt(3, age);
            statement.setString(4, course);
            statement.setInt(5, studentId);
            if (statement.executeUpdate() > 0) {
                return true;
            }

            try (PreparedStatement check = connection.prepareStatement(
                    "SELECT 1 FROM students WHERE student_id = ?")) {
                check.setInt(1, studentId);
                try (ResultSet results = check.executeQuery()) {
                    return results.next();
                }
            }
        }
    }

    public boolean delete(int studentId) throws SQLException {
        String sql = "DELETE FROM students WHERE student_id = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, studentId);
            return statement.executeUpdate() == 1;
        }
    }

    private static AcademyStudent readStudent(ResultSet results) throws SQLException {
        return new AcademyStudent(
                results.getInt("student_id"),
                results.getString("full_name"),
                results.getString("email"),
                results.getInt("age"),
                results.getString("course"));
    }
}
