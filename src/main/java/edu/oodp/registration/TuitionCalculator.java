package edu.oodp.registration;

import java.math.BigDecimal;
import java.util.EnumMap;
import java.util.Map;

interface StudentVisitor {
    BigDecimal visitUndergraduate(UndergraduateStudent student);
    BigDecimal visitGraduate(GraduateStudent student);
    BigDecimal visitGrader(Grader student);
    BigDecimal visitTeachingAssistant(TeachingAssistant student);
}

public final class TuitionCalculator implements StudentVisitor {
    private final Map<StudentType, BigDecimal> rates = new EnumMap<>(StudentType.class);

    public void setRate(StudentType type, BigDecimal amount) {
        if (amount == null || amount.signum() < 0) throw new IllegalArgumentException("Tuition rate must be zero or greater.");
        rates.put(type, amount);
    }

    public BigDecimal calculate(Student student) { return student.accept(this); }
    @Override public BigDecimal visitUndergraduate(UndergraduateStudent student) { return rate(StudentType.UNDERGRADUATE); }
    @Override public BigDecimal visitGraduate(GraduateStudent student) { return rate(StudentType.GRADUATE); }
    @Override public BigDecimal visitGrader(Grader student) { return rate(StudentType.GRADER); }
    @Override public BigDecimal visitTeachingAssistant(TeachingAssistant student) { return rate(StudentType.TEACHING_ASSISTANT); }

    private BigDecimal rate(StudentType type) {
        BigDecimal amount = rates.get(type);
        if (amount == null) throw new IllegalStateException("Tuition rate is not configured for " + type + ".");
        return amount;
    }
}
