package com.oodp.registration.factory;

import com.oodp.registration.domain.Student;
import com.oodp.registration.domain.UndergraduateStudent;

public final class UndergraduateStudentCreator extends StudentCreator {
    @Override
    public Student createStudent(String id, String name) {
        return new UndergraduateStudent(id, name);
    }
}
