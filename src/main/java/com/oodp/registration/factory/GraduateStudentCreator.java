package com.oodp.registration.factory;

import com.oodp.registration.domain.GraduateStudent;
import com.oodp.registration.domain.Student;

public final class GraduateStudentCreator extends StudentCreator {
    @Override
    public Student createStudent(String id, String name) {
        return new GraduateStudent(id, name);
    }
}
