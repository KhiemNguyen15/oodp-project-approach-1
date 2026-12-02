package com.oodp.registration.factory;

import com.oodp.registration.domain.Student;

public abstract class StudentCreator {
    public abstract Student createStudent(String id, String name);
}
