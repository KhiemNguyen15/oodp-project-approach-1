package com.oodp.registration.gui;

import com.oodp.registration.domain.Grade;
import com.oodp.registration.domain.Student;

import javax.swing.JPanel;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.List;
import java.util.Locale;

public final class GradeChartPanel extends JPanel {
    private static final Color NAVY = new Color(23, 50, 77);
    private static final Color BLUE = new Color(37, 99, 235);
    private static final Color GRID = new Color(220, 226, 234);
    private static final Color GOLD = new Color(217, 119, 6);

    private Student student;
    private boolean honorStudent;
    private String requestSource = "";

    public GradeChartPanel() {
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(700, 480));
        getAccessibleContext().setAccessibleName("Graphical transcript chart");
    }

    public void showTranscript(Student student, boolean honorStudent, String requestSource) {
        this.student = student;
        this.honorStudent = honorStudent;
        this.requestSource = requestSource;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g = (Graphics2D) graphics.create();
        try {
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            if (student == null) {
                drawCenteredMessage(g, "Select a student to display a transcript.");
                return;
            }

            drawHeader(g);
            List<Grade> grades = student.getTranscript().getGrades();
            if (grades.isEmpty()) {
                drawCenteredMessage(g, "No grades recorded.");
                return;
            }

            drawBars(g, grades);
        } finally {
            g.dispose();
        }
    }

    private void drawHeader(Graphics2D g) {
        g.setColor(NAVY);
        g.setFont(getFont().deriveFont(Font.BOLD, 22f));
        g.drawString("Grade chart - " + student.getName(), 28, 38);

        g.setColor(new Color(90, 102, 116));
        g.setFont(getFont().deriveFont(Font.PLAIN, 13f));
        g.drawString(student.getId() + "  |  " + requestSource, 28, 61);

        if (honorStudent) {
            g.setColor(new Color(255, 247, 214));
            g.fillRoundRect(28, 72, 142, 28, 12, 12);
            g.setColor(GOLD);
            g.setFont(getFont().deriveFont(Font.BOLD, 12f));
            g.drawString("HONOR STUDENT", 43, 91);
        }
    }

    private void drawBars(Graphics2D g, List<Grade> grades) {
        int left = Math.min(210, Math.max(145, getWidth() / 4));
        int right = 65;
        int top = honorStudent ? 126 : 104;
        int bottom = 54;
        int chartWidth = Math.max(120, getWidth() - left - right);
        int chartHeight = Math.max(100, getHeight() - top - bottom);

        g.setFont(getFont().deriveFont(Font.PLAIN, 11f));
        g.setStroke(new BasicStroke(1f));
        for (int score = 0; score <= 100; score += 25) {
            int x = left + (int) Math.round(chartWidth * score / 100.0);
            g.setColor(GRID);
            g.drawLine(x, top, x, top + chartHeight);
            g.setColor(new Color(100, 110, 122));
            String label = Integer.toString(score);
            g.drawString(label, x - g.getFontMetrics().stringWidth(label) / 2, top + chartHeight + 22);
        }

        int slotHeight = Math.max(36, chartHeight / grades.size());
        int barHeight = Math.min(34, Math.max(18, slotHeight - 12));
        FontMetrics nameMetrics = g.getFontMetrics(getFont().deriveFont(Font.PLAIN, 13f));

        for (int index = 0; index < grades.size(); index++) {
            Grade grade = grades.get(index);
            int y = top + index * slotHeight + (slotHeight - barHeight) / 2;
            int barWidth = (int) Math.round(chartWidth * grade.score() / 100.0);

            g.setColor(BLUE);
            g.fillRoundRect(left, y, Math.max(2, barWidth), barHeight, 10, 10);

            g.setColor(NAVY);
            g.setFont(getFont().deriveFont(Font.PLAIN, 13f));
            String courseName = fitText(grade.courseName(), nameMetrics, left - 44);
            g.drawString(courseName, left - 16 - nameMetrics.stringWidth(courseName),
                    y + (barHeight + nameMetrics.getAscent()) / 2 - 2);

            g.setFont(getFont().deriveFont(Font.BOLD, 12f));
            g.drawString(String.format(Locale.US, "%.1f", grade.score()),
                    Math.min(left + barWidth + 8, getWidth() - right + 8),
                    y + (barHeight + g.getFontMetrics().getAscent()) / 2 - 2);
        }
    }

    private void drawCenteredMessage(Graphics2D g, String message) {
        g.setColor(new Color(90, 102, 116));
        g.setFont(getFont().deriveFont(Font.PLAIN, 16f));
        FontMetrics metrics = g.getFontMetrics();
        int x = Math.max(20, (getWidth() - metrics.stringWidth(message)) / 2);
        int y = Math.max(50, getHeight() / 2);
        g.drawString(message, x, y);
    }

    private static String fitText(String text, FontMetrics metrics, int maxWidth) {
        if (metrics.stringWidth(text) <= maxWidth) {
            return text;
        }
        String suffix = "...";
        int length = text.length();
        while (length > 1 && metrics.stringWidth(text.substring(0, length) + suffix) > maxWidth) {
            length--;
        }
        return text.substring(0, length) + suffix;
    }
}
