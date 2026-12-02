package com.oodp.registration.view;

import com.oodp.registration.domain.Grade;
import com.oodp.registration.domain.Student;

import java.util.Locale;

public final class GraphicalTranscriptView implements TranscriptOutput {
    private static final int BAR_WIDTH = 20;

    @Override
    public String render(Student student) {
        StringBuilder output = new StringBuilder();
        output.append("Grade chart for ")
                .append(student.getName())
                .append(" (")
                .append(student.getId())
                .append(")\n");

        if (student.getTranscript().getGrades().isEmpty()) {
            return output.append("No grades recorded.\n").toString();
        }

        for (Grade grade : student.getTranscript().getGrades()) {
            int filled = (int) Math.round(grade.score() / 100.0 * BAR_WIDTH);
            String bar = "#".repeat(filled) + "-".repeat(BAR_WIDTH - filled);
            output.append(String.format(Locale.US, "%-16s [%s] %5.1f%n",
                    grade.courseName(), bar, grade.score()));
        }
        return output.toString();
    }
}
