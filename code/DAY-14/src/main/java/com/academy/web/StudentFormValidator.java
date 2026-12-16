package com.academy.web;

final class StudentFormValidator {
    private StudentFormValidator() {
    }

    static String validate(String fullName, String email, String ageValue, String course) {
        if (fullName.isEmpty() || email.isEmpty() || ageValue.isEmpty() || course.isEmpty()) {
            return "Please complete all required fields.";
        }
        if (fullName.length() > 150 || email.length() > 254 || course.length() > 150) {
            return "Full name and course must be 150 characters or fewer, and email must be 254 characters or fewer.";
        }
        if (!email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            return "Enter a valid email address.";
        }
        try {
            int age = Integer.parseInt(ageValue);
            if (age < 16 || age > 100) {
                return "Age must be between 16 and 100.";
            }
        } catch (NumberFormatException exception) {
            return "Enter a whole-number age between 16 and 100.";
        }
        return null;
    }
}
