package com.oodp.registration.view;

import com.oodp.registration.domain.Student;

import java.util.Locale;

public final class StatisticalTranscriptView implements TranscriptOutput {
    @Override
    public String render(Student student) {
        StringBuilder output = new StringBuilder();
        output.append("Statistical transcript report for ")
                .append(student.getName())
                .append(" (")
                .append(student.getId())
                .append(")\n");

        int gradeCount = student.getTranscript().getGrades().size();
        if (gradeCount == 0) {
            return output.append("No grades recorded.\n").toString();
        }

        output.append("Courses: ").append(gradeCount).append('\n');
        output.append(String.format(Locale.US, "Average: %.1f%n",
                student.getTranscript().average().orElseThrow()));
        output.append(String.format(Locale.US, "Highest: %.1f%n",
                student.getTranscript().highest().orElseThrow()));
        output.append(String.format(Locale.US, "Lowest: %.1f%n",
                student.getTranscript().lowest().orElseThrow()));
        return output.toString();
    }
}
