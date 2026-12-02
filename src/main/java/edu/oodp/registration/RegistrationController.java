package edu.oodp.registration;

import java.math.BigDecimal;

public final class RegistrationController {
    private final RegistrationModel model;
    private final TuitionCalculator tuitionCalculator;

    public RegistrationController(RegistrationModel model, TuitionCalculator tuitionCalculator) {
        this.model = model;
        this.tuitionCalculator = tuitionCalculator;
    }

    public Student registerStudent(StudentFactory factory, String studentId, String name) {
        Student student = factory.createStudent(studentId, name);
        model.addStudent(student);
        return student;
    }

    public void receiveCanvasGrade(String studentId, String courseCode, BigDecimal grade) {
        model.recordGrade(studentId, courseCode, grade);
    }

    public void requestTranscript(String studentId, TranscriptView view, boolean honorStudent) {
        Student student = model.findStudent(studentId);
        view.display(honorStudent ? new HonorStudentDecorator(student) : student);
    }

    public BigDecimal calculateTuition(String studentId) { return tuitionCalculator.calculate(model.findStudent(studentId)); }
    public void setTuitionRate(StudentType type, BigDecimal amount) { tuitionCalculator.setRate(type, amount); }
}

final class CanvasGateway {
    private final RegistrationController controller;
    CanvasGateway(RegistrationController controller) { this.controller = controller; }
    void submitGrade(String studentId, String courseCode, BigDecimal grade) { controller.receiveCanvasGrade(studentId, courseCode, grade); }
    void requestTranscript(String studentId, TranscriptView view, boolean honor) { controller.requestTranscript(studentId, view, honor); }
}

final class ASAPGateway {
    private final RegistrationController controller;
    ASAPGateway(RegistrationController controller) { this.controller = controller; }
    void requestTranscript(String studentId, TranscriptView view, boolean honor) { controller.requestTranscript(studentId, view, honor); }
}
