package com.oodp.registration.visitor;

import com.oodp.registration.domain.GraderStudent;
import com.oodp.registration.domain.GraduateStudent;
import com.oodp.registration.domain.TeachingAssistantStudent;
import com.oodp.registration.domain.UndergraduateStudent;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public final class TuitionCalculatorVisitor implements TuitionVisitor {
    public static final BigDecimal DEFAULT_UNDERGRADUATE_RATE = new BigDecimal("12000.00");
    public static final BigDecimal DEFAULT_GRADUATE_RATE = new BigDecimal("15000.00");
    public static final BigDecimal DEFAULT_GRADER_RATE = new BigDecimal("6000.00");
    public static final BigDecimal DEFAULT_TEACHING_ASSISTANT_RATE = new BigDecimal("4500.00");

    private final BigDecimal undergraduateRate;
    private final BigDecimal graduateRate;
    private final BigDecimal graderRate;
    private final BigDecimal teachingAssistantRate;

    public TuitionCalculatorVisitor() {
        this(DEFAULT_UNDERGRADUATE_RATE, DEFAULT_GRADUATE_RATE,
                DEFAULT_GRADER_RATE, DEFAULT_TEACHING_ASSISTANT_RATE);
    }

    public TuitionCalculatorVisitor(
            BigDecimal undergraduateRate,
            BigDecimal graduateRate,
            BigDecimal graderRate,
            BigDecimal teachingAssistantRate) {
        this.undergraduateRate = validRate(undergraduateRate, "undergraduateRate");
        this.graduateRate = validRate(graduateRate, "graduateRate");
        this.graderRate = validRate(graderRate, "graderRate");
        this.teachingAssistantRate = validRate(teachingAssistantRate, "teachingAssistantRate");
    }

    @Override
    public BigDecimal visit(UndergraduateStudent student) {
        return undergraduateRate;
    }

    @Override
    public BigDecimal visit(GraduateStudent student) {
        return graduateRate;
    }

    @Override
    public BigDecimal visit(GraderStudent student) {
        return graderRate;
    }

    @Override
    public BigDecimal visit(TeachingAssistantStudent student) {
        return teachingAssistantRate;
    }

    private static BigDecimal validRate(BigDecimal value, String name) {
        Objects.requireNonNull(value, name + " cannot be null");
        if (value.signum() < 0) {
            throw new IllegalArgumentException(name + " cannot be negative");
        }
        return value.setScale(2, RoundingMode.HALF_UP);
    }
}
