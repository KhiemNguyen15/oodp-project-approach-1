package com.oodp.registration.model;

import com.oodp.registration.domain.Grade;
import com.oodp.registration.domain.Student;
import com.oodp.registration.visitor.TuitionVisitor;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;

public final class RegistrationModel {
    private final Map<String, Student> students = new LinkedHashMap<>();

    public void storeStudent(Student student) {
        Objects.requireNonNull(student, "student cannot be null");
        if (students.putIfAbsent(student.getId(), student) != null) {
            throw new IllegalArgumentException("A student with ID " + student.getId() + " already exists");
        }
    }

    public void recordGrade(String studentId, Grade grade) {
        getStudent(studentId).getTranscript().addGrade(Objects.requireNonNull(grade));
    }

    public Student getStudent(String studentId) {
        Student student = students.get(studentId);
        if (student == null) {
            throw new NoSuchElementException("No student found with ID " + studentId);
        }
        return student;
    }

    public Collection<Student> getStudents() {
        return Collections.unmodifiableCollection(students.values());
    }

    public BigDecimal calculateTuition(String studentId, TuitionVisitor visitor) {
        return getStudent(studentId).accept(Objects.requireNonNull(visitor));
    }
}
