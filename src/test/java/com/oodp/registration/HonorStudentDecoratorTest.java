package com.oodp.registration;

import com.oodp.registration.decorator.HonorStudentTranscriptDecorator;
import com.oodp.registration.domain.Grade;
import com.oodp.registration.domain.Student;
import com.oodp.registration.domain.UndergraduateStudent;
import com.oodp.registration.view.TextTranscriptView;
import com.oodp.registration.view.TranscriptOutput;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HonorStudentDecoratorTest {
    @Test
    void addsHonorDesignationWithoutChangingBaseView() {
        Student student = new UndergraduateStudent("U1", "Avery");
        student.getTranscript().addGrade(new Grade("Software Design", 95.0));
        TranscriptOutput baseView = new TextTranscriptView();
        TranscriptOutput decoratedView = new HonorStudentTranscriptDecorator(baseView);

        assertFalse(baseView.render(student).contains("HONOR STUDENT"));
        assertTrue(decoratedView.render(student).startsWith("*** HONOR STUDENT ***"));
        assertTrue(decoratedView.render(student).contains("Software Design"));
    }
}
