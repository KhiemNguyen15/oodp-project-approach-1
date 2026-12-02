package com.oodp.registration.view;

import com.oodp.registration.domain.Student;

@FunctionalInterface
public interface TranscriptOutput {
    String render(Student student);
}
