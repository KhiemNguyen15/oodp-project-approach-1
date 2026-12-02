package edu.oodp.registration;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public final class Transcript {
    private final Map<String, CourseGrade> courseGrades = new LinkedHashMap<>();

    public void addGrade(String courseCode, BigDecimal grade) {
        String code = Student.requireText(courseCode, "Course code");
        if (grade == null || grade.signum() < 0) throw new IllegalArgumentException("Grade must be zero or greater.");
        // shortcut: one current grade per course; add a term/attempt key if retakes are modeled.
        courseGrades.put(code.toUpperCase(Locale.ROOT), new CourseGrade(code, grade));
    }

    public List<CourseGrade> courseGrades() { return List.copyOf(courseGrades.values()); }

    public TranscriptStatistics calculateStatistics() {
        if (courseGrades.isEmpty()) return new TranscriptStatistics(0, null);
        BigDecimal total = courseGrades.values().stream().map(CourseGrade::grade).reduce(BigDecimal.ZERO, BigDecimal::add);
        return new TranscriptStatistics(courseGrades.size(), total.divide(BigDecimal.valueOf(courseGrades.size()), 2, RoundingMode.HALF_UP));
    }
}

record CourseGrade(String courseCode, BigDecimal grade) {}
record TranscriptStatistics(int gradeCount, BigDecimal averageGrade) {}
