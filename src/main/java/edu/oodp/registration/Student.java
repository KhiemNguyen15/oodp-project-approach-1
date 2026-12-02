package edu.oodp.registration;

import java.math.BigDecimal;

public abstract class Student {
    private final String studentId;
    private final String name;
    private final Transcript transcript;

    protected Student(String studentId, String name) {
        this(studentId, name, new Transcript());
    }

    protected Student(String studentId, String name, Transcript transcript) {
        this.studentId = requireText(studentId, "Student ID");
        this.name = requireText(name, "Name");
        this.transcript = transcript;
    }

    public String studentId() { return studentId; }
    public String name() { return name; }
    public Transcript transcript() { return transcript; }
    public abstract StudentType type();
    public abstract BigDecimal accept(StudentVisitor visitor);
    public boolean isHonorStudent() { return false; }

    protected static String requireText(String value, String label) {
        if (value == null || value.isBlank()) throw new IllegalArgumentException(label + " is required.");
        return value.trim();
    }
}

enum StudentType {
    UNDERGRADUATE("Undergraduate"), GRADUATE("Graduate"), GRADER("Grader"), TEACHING_ASSISTANT("Teaching assistant");

    private final String label;
    StudentType(String label) { this.label = label; }
    @Override public String toString() { return label; }
}

final class UndergraduateStudent extends Student {
    UndergraduateStudent(String id, String name) { super(id, name); }
    @Override public StudentType type() { return StudentType.UNDERGRADUATE; }
    @Override public BigDecimal accept(StudentVisitor visitor) { return visitor.visitUndergraduate(this); }
}

final class GraduateStudent extends Student {
    GraduateStudent(String id, String name) { super(id, name); }
    @Override public StudentType type() { return StudentType.GRADUATE; }
    @Override public BigDecimal accept(StudentVisitor visitor) { return visitor.visitGraduate(this); }
}

final class Grader extends Student {
    Grader(String id, String name) { super(id, name); }
    @Override public StudentType type() { return StudentType.GRADER; }
    @Override public BigDecimal accept(StudentVisitor visitor) { return visitor.visitGrader(this); }
}

final class TeachingAssistant extends Student {
    TeachingAssistant(String id, String name) { super(id, name); }
    @Override public StudentType type() { return StudentType.TEACHING_ASSISTANT; }
    @Override public BigDecimal accept(StudentVisitor visitor) { return visitor.visitTeachingAssistant(this); }
}

final class HonorStudentDecorator extends Student {
    private final Student wrappedStudent;

    HonorStudentDecorator(Student student) {
        super(student.studentId(), student.name(), student.transcript());
        wrappedStudent = student;
    }

    @Override public StudentType type() { return wrappedStudent.type(); }
    @Override public BigDecimal accept(StudentVisitor visitor) { return wrappedStudent.accept(visitor); }
    @Override public boolean isHonorStudent() { return true; }
}
