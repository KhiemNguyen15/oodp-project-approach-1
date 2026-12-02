package com.oodp.registration.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.OptionalDouble;

public final class Transcript {
    private final List<Grade> grades = new ArrayList<>();

    public void addGrade(Grade grade) {
        grades.add(Objects.requireNonNull(grade, "grade cannot be null"));
    }

    public List<Grade> getGrades() {
        return Collections.unmodifiableList(grades);
    }

    public OptionalDouble average() {
        return grades.stream().mapToDouble(Grade::score).average();
    }

    public OptionalDouble highest() {
        return grades.stream().mapToDouble(Grade::score).max();
    }

    public OptionalDouble lowest() {
        return grades.stream().mapToDouble(Grade::score).min();
    }
}
