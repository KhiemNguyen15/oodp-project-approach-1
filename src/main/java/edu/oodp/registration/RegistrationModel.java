package edu.oodp.registration;

import java.math.BigDecimal;
import java.util.Map;
import java.util.LinkedHashMap;

public final class RegistrationModel {
    private final Map<String, Student> students = new LinkedHashMap<>();

    public void addStudent(Student student) {
        if (students.putIfAbsent(student.studentId(), student) != null)
            throw new IllegalArgumentException("A student with ID " + student.studentId() + " is already registered.");
    }

    public Student findStudent(String studentId) {
        Student student = students.get(studentId);
        if (student == null) throw new IllegalArgumentException("No student found with ID " + studentId + ".");
        return student;
    }

    public void recordGrade(String studentId, String courseCode, BigDecimal grade) {
        findStudent(studentId).transcript().addGrade(courseCode, grade);
    }
}
