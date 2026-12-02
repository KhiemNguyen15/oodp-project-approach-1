package com.oodp.registration.factory;

import com.oodp.registration.domain.Student;
import com.oodp.registration.domain.TeachingAssistantStudent;

public final class TeachingAssistantStudentCreator extends StudentCreator {
    @Override
    public Student createStudent(String id, String name) {
        return new TeachingAssistantStudent(id, name);
    }
}
