package com.oodp.registration;

import com.oodp.registration.domain.GraderStudent;
import com.oodp.registration.domain.GraduateStudent;
import com.oodp.registration.domain.TeachingAssistantStudent;
import com.oodp.registration.domain.UndergraduateStudent;
import com.oodp.registration.factory.GraderStudentCreator;
import com.oodp.registration.factory.GraduateStudentCreator;
import com.oodp.registration.factory.TeachingAssistantStudentCreator;
import com.oodp.registration.factory.UndergraduateStudentCreator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;

class FactoryMethodTest {
    @Test
    void eachCreatorBuildsItsDesignatedStudentType() {
        assertInstanceOf(UndergraduateStudent.class,
                new UndergraduateStudentCreator().createStudent("U1", "Undergraduate"));
        assertInstanceOf(GraduateStudent.class,
                new GraduateStudentCreator().createStudent("G1", "Graduate"));
        assertInstanceOf(GraderStudent.class,
                new GraderStudentCreator().createStudent("R1", "Grader"));
        assertInstanceOf(TeachingAssistantStudent.class,
                new TeachingAssistantStudentCreator().createStudent("T1", "Teaching Assistant"));
    }
}
