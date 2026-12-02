package com.oodp.registration;

import com.oodp.registration.domain.GraderStudent;
import com.oodp.registration.domain.GraduateStudent;
import com.oodp.registration.domain.TeachingAssistantStudent;
import com.oodp.registration.domain.UndergraduateStudent;
import com.oodp.registration.visitor.TuitionCalculatorVisitor;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TuitionVisitorTest {
    private final TuitionCalculatorVisitor visitor = new TuitionCalculatorVisitor();

    @Test
    void calculatesTuitionForEveryStudentType() {
        assertEquals(new BigDecimal("12000.00"),
                new UndergraduateStudent("U1", "Undergraduate").accept(visitor));
        assertEquals(new BigDecimal("15000.00"),
                new GraduateStudent("G1", "Graduate").accept(visitor));
        assertEquals(new BigDecimal("6000.00"),
                new GraderStudent("R1", "Grader").accept(visitor));
        assertEquals(new BigDecimal("4500.00"),
                new TeachingAssistantStudent("T1", "Teaching Assistant").accept(visitor));
    }
}
