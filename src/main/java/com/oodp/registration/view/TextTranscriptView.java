package com.oodp.registration.view;

import com.oodp.registration.domain.Grade;
import com.oodp.registration.domain.Student;

import java.util.Locale;

public final class TextTranscriptView implements TranscriptOutput {
    @Override
    public String render(Student student) {
        StringBuilder output = new StringBuilder();
        output.append("Transcript for ")
                .append(student.getName())
                .append(" (")
                .append(student.getId())
                .append(")\n");

        if (student.getTranscript().getGrades().isEmpty()) {
            return output.append("No grades recorded.\n").toString();
        }

        output.append(String.format(Locale.US, "%-20s %6s%n", "Course", "Score"));
        for (Grade grade : student.getTranscript().getGrades()) {
            output.append(String.format(Locale.US, "%-20s %6.1f%n",
                    grade.courseName(), grade.score()));
        }
        output.append(String.format(Locale.US, "Average: %.1f%n",
                student.getTranscript().average().orElseThrow()));
        return output.toString();
    }
}
