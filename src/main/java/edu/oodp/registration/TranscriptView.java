package edu.oodp.registration;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.GraphicsEnvironment;
import java.math.BigDecimal;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;

interface TranscriptView {
    void display(Student student);
}

final class TextTranscriptView implements TranscriptView {
    @Override public void display(Student student) {
        System.out.println("\nTranscript — " + student.name() + " (" + student.studentId() + ", " + student.type() + ")" + honorLabel(student));
        if (student.transcript().courseGrades().isEmpty()) {
            System.out.println("No grades recorded.");
            return;
        }
        student.transcript().courseGrades().forEach(g -> System.out.println("- " + g.courseCode() + ": " + g.grade().stripTrailingZeros().toPlainString()));
        System.out.println("Average grade: " + average(student));
    }

    static String honorLabel(Student student) { return student.isHonorStudent() ? " [HONOR STUDENT]" : ""; }
    static String average(Student student) {
        BigDecimal value = student.transcript().calculateStatistics().averageGrade();
        return value == null ? "N/A" : value.stripTrailingZeros().toPlainString();
    }
}

final class StatisticsReportView implements TranscriptView {
    @Override public void display(Student student) {
        TranscriptStatistics stats = student.transcript().calculateStatistics();
        System.out.println("\nTranscript statistics — " + student.name() + " (" + student.studentId() + ")" + TextTranscriptView.honorLabel(student));
        System.out.println("Grades recorded: " + stats.gradeCount());
        System.out.println("Average grade: " + (stats.averageGrade() == null ? "N/A" : stats.averageGrade().stripTrailingZeros().toPlainString()));
    }
}

final class ChartTranscriptView implements TranscriptView {
    @Override public void display(Student student) {
        List<CourseGrade> grades = student.transcript().courseGrades();
        if (grades.isEmpty()) {
            System.out.println("No grades available to chart.");
            return;
        }
        if (GraphicsEnvironment.isHeadless()) {
            printTextChart(student, grades);
            return;
        }
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Transcript chart — " + student.name() + TextTranscriptView.honorLabel(student));
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame.add(new JScrollPane(new GradeChart(grades)));
            frame.setSize(850, 480);
            frame.setLocationByPlatform(true);
            frame.setVisible(true);
        });
    }

    private void printTextChart(Student student, List<CourseGrade> grades) {
        BigDecimal max = grades.stream().map(CourseGrade::grade).max(BigDecimal::compareTo).orElse(BigDecimal.ONE);
        System.out.println("\nGrade chart — " + student.name() + TextTranscriptView.honorLabel(student));
        for (CourseGrade grade : grades) {
            int bars = max.signum() == 0 ? 0 : grade.grade().multiply(BigDecimal.valueOf(40)).divide(max, 0, java.math.RoundingMode.HALF_UP).intValue();
            System.out.printf("%-12s %s %s%n", grade.courseCode(), "█".repeat(bars), grade.grade().stripTrailingZeros().toPlainString());
        }
    }

    private static final class GradeChart extends JPanel {
        private final List<CourseGrade> grades;
        private final BigDecimal max;

        private GradeChart(List<CourseGrade> grades) {
            this.grades = grades;
            this.max = grades.stream().map(CourseGrade::grade).max(BigDecimal::compareTo).orElse(BigDecimal.ONE).max(BigDecimal.ONE);
            setBackground(Color.WHITE);
            setPreferredSize(new Dimension(Math.max(750, grades.size() * 110), 400));
        }

        @Override protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            int base = getHeight() - 60;
            g.setColor(Color.DARK_GRAY);
            g.drawLine(45, 30, 45, base);
            g.drawLine(45, base, getWidth() - 20, base);
            for (int i = 0; i < grades.size(); i++) {
                CourseGrade grade = grades.get(i);
                int x = 65 + i * 110;
                int height = grade.grade().multiply(BigDecimal.valueOf(base - 50)).divide(max, 0, java.math.RoundingMode.HALF_UP).intValue();
                g.setColor(new Color(66, 133, 244));
                g.fillRect(x, base - height, 55, height);
                g.setColor(Color.DARK_GRAY);
                g.drawString(grade.grade().stripTrailingZeros().toPlainString(), x, Math.max(22, base - height - 8));
                g.drawString(grade.courseCode(), x - 8, base + 20);
            }
        }
    }
}
