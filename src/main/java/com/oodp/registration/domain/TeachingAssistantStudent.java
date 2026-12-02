package com.oodp.registration.domain;

import com.oodp.registration.visitor.TuitionVisitor;

import java.math.BigDecimal;

public final class TeachingAssistantStudent extends Student {
    public TeachingAssistantStudent(String id, String name) {
        super(id, name);
    }

    @Override
    public BigDecimal accept(TuitionVisitor visitor) {
        return visitor.visit(this);
    }
}
