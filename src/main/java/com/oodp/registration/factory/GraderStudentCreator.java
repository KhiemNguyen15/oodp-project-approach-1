package com.oodp.registration.factory;

import com.oodp.registration.domain.GraderStudent;
import com.oodp.registration.domain.Student;

public final class GraderStudentCreator extends StudentCreator {
    @Override
    public Student createStudent(String id, String name) {
        return new GraderStudent(id, name);
    }
}
