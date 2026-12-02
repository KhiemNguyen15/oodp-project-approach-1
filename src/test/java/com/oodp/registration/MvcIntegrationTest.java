package com.oodp.registration;

import com.oodp.registration.controller.RegistrationController;
import com.oodp.registration.factory.UndergraduateStudentCreator;
import com.oodp.registration.model.RegistrationModel;
import com.oodp.registration.view.GraphicalTranscriptView;
import com.oodp.registration.view.StatisticalTranscriptView;
import com.oodp.registration.view.TextTranscriptView;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class MvcIntegrationTest {
    private RegistrationController controller;

    @BeforeEach
    void setUp() {
        controller = new RegistrationController(new RegistrationModel());
        controller.registerStudent(new UndergraduateStudentCreator(), "U1", "Avery");
        controller.receiveGradeFromCanvas("U1", "Software Design", 90.0);
        controller.receiveGradeFromCanvas("U1", "Algorithms", 80.0);
    }

    @Test
    void studentRequestUsesCanvasAndTextView() {
        String output = controller.requestTranscriptFromCanvas("U1", new TextTranscriptView());

        assertTrue(output.contains("Student request via Canvas"));
        assertTrue(output.contains("Software Design"));
        assertTrue(output.contains("Average: 85.0"));
    }

    @Test
    void managementRequestUsesAsapAndGraphicalView() {
        String output = controller.requestTranscriptFromAsap("U1", new GraphicalTranscriptView());

        assertTrue(output.contains("Management request via ASAP"));
        assertTrue(output.contains("Grade chart"));
        assertTrue(output.contains("[#"));
    }

    @Test
    void statisticalViewCalculatesTranscriptSummary() {
        String output = controller.requestTranscriptFromAsap("U1", new StatisticalTranscriptView());

        assertTrue(output.contains("Courses: 2"));
        assertTrue(output.contains("Average: 85.0"));
        assertTrue(output.contains("Highest: 90.0"));
        assertTrue(output.contains("Lowest: 80.0"));
    }
}
