package com.oodp.registration.controller;

import com.oodp.registration.domain.Grade;
import com.oodp.registration.domain.Student;
import com.oodp.registration.factory.StudentCreator;
import com.oodp.registration.model.RegistrationModel;
import com.oodp.registration.view.TranscriptOutput;
import com.oodp.registration.visitor.TuitionVisitor;

import java.math.BigDecimal;
import java.util.Objects;

public final class RegistrationController {
    private final RegistrationModel model;

    public RegistrationController(RegistrationModel model) {
        this.model = Objects.requireNonNull(model, "model cannot be null");
    }

    public Student registerStudent(StudentCreator creator, String id, String name) {
        Student student = Objects.requireNonNull(creator, "creator cannot be null")
                .createStudent(id, name);
        model.storeStudent(student);
        return student;
    }

    public void receiveGradeFromCanvas(String studentId, String courseName, double score) {
        model.recordGrade(studentId, new Grade(courseName, score));
    }

    public String requestTranscriptFromCanvas(String studentId, TranscriptOutput output) {
        return renderTranscript("Student request via Canvas", studentId, output);
    }

    public String requestTranscriptFromAsap(String studentId, TranscriptOutput output) {
        return renderTranscript("Management request via ASAP", studentId, output);
    }

    public BigDecimal calculateTuition(String studentId, TuitionVisitor visitor) {
        return model.calculateTuition(studentId, visitor);
    }

    private String renderTranscript(String source, String studentId, TranscriptOutput output) {
        Student student = model.getStudent(studentId);
        return "[" + source + "]\n"
                + Objects.requireNonNull(output, "output cannot be null").render(student);
    }
}
