package com.oodp.registration.visitor;

import com.oodp.registration.domain.GraderStudent;
import com.oodp.registration.domain.GraduateStudent;
import com.oodp.registration.domain.TeachingAssistantStudent;
import com.oodp.registration.domain.UndergraduateStudent;

import java.math.BigDecimal;

public interface TuitionVisitor {
    BigDecimal visit(UndergraduateStudent student);

    BigDecimal visit(GraduateStudent student);

    BigDecimal visit(GraderStudent student);

    BigDecimal visit(TeachingAssistantStudent student);
}
