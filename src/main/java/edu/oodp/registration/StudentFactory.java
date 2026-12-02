package edu.oodp.registration;

public abstract class StudentFactory {
    public abstract Student createStudent(String studentId, String name);
}

final class UndergraduateStudentFactory extends StudentFactory {
    @Override public UndergraduateStudent createStudent(String id, String name) { return new UndergraduateStudent(id, name); }
}

final class GraduateStudentFactory extends StudentFactory {
    @Override public GraduateStudent createStudent(String id, String name) { return new GraduateStudent(id, name); }
}

final class GraderFactory extends StudentFactory {
    @Override public Grader createStudent(String id, String name) { return new Grader(id, name); }
}

final class TeachingAssistantFactory extends StudentFactory {
    @Override public TeachingAssistant createStudent(String id, String name) { return new TeachingAssistant(id, name); }
}
