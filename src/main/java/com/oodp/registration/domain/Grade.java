package com.oodp.registration.domain;

import java.util.Objects;

public record Grade(String courseName, double score) {
    public Grade {
        Objects.requireNonNull(courseName, "courseName cannot be null");
        if (courseName.isBlank()) {
            throw new IllegalArgumentException("courseName cannot be blank");
        }
        if (!Double.isFinite(score) || score < 0.0 || score > 100.0) {
            throw new IllegalArgumentException("score must be between 0 and 100");
        }
    }
}
