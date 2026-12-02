package com.oodp.registration.domain;

import com.oodp.registration.visitor.TuitionVisitor;

import java.math.BigDecimal;
import java.util.Objects;

public abstract class Student {
    private final String id;
    private final String name;
    private final Transcript transcript = new Transcript();

    protected Student(String id, String name) {
        this.id = requireText(id, "id");
        this.name = requireText(name, "name");
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Transcript getTranscript() {
        return transcript;
    }

    public abstract BigDecimal accept(TuitionVisitor visitor);

    private static String requireText(String value, String field) {
        Objects.requireNonNull(value, field + " cannot be null");
        if (value.isBlank()) {
            throw new IllegalArgumentException(field + " cannot be blank");
        }
        return value;
    }
}
