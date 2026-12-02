package com.oodp.registration.app;

import com.oodp.registration.controller.RegistrationController;
import com.oodp.registration.decorator.HonorStudentTranscriptDecorator;
import com.oodp.registration.domain.Student;
import com.oodp.registration.factory.GraderStudentCreator;
import com.oodp.registration.factory.GraduateStudentCreator;
import com.oodp.registration.factory.TeachingAssistantStudentCreator;
import com.oodp.registration.factory.UndergraduateStudentCreator;
import com.oodp.registration.gui.RegistrationGui;
import com.oodp.registration.model.RegistrationModel;
import com.oodp.registration.view.GraphicalTranscriptView;
import com.oodp.registration.view.StatisticalTranscriptView;
import com.oodp.registration.view.TextTranscriptView;
import com.oodp.registration.view.TranscriptOutput;
import com.oodp.registration.visitor.TuitionCalculatorVisitor;

import java.math.BigDecimal;
import java.awt.GraphicsEnvironment;

public final class RegistrationApplication {
    private RegistrationApplication() {
    }

    public static void main(String[] args) {
        boolean consoleRequested = args.length > 0 && "--console".equalsIgnoreCase(args[0]);
        if (!consoleRequested && !GraphicsEnvironment.isHeadless()) {
            RegistrationGui.launch();
            return;
        }

        runConsoleDemo();
    }

    private static void runConsoleDemo() {
        RegistrationModel model = new RegistrationModel();
        RegistrationController controller = new RegistrationController(model);

        controller.registerStudent(new UndergraduateStudentCreator(), "U100", "Avery Johnson");
        controller.registerStudent(new GraduateStudentCreator(), "G200", "Morgan Lee");
        controller.registerStudent(new GraderStudentCreator(), "R300", "Jordan Smith");
        controller.registerStudent(new TeachingAssistantStudentCreator(), "T400", "Casey Patel");

        addGrades(controller, "U100", 94.0, 88.0, 91.0);
        addGrades(controller, "G200", 89.0, 93.0, 86.0);
        addGrades(controller, "R300", 85.0, 90.0, 87.0);
        addGrades(controller, "T400", 96.0, 92.0, 94.0);

        TranscriptOutput textView = new TextTranscriptView();
        TranscriptOutput chartView = new GraphicalTranscriptView();
        TranscriptOutput statisticsView = new StatisticalTranscriptView();
        TranscriptOutput honorTextView = new HonorStudentTranscriptDecorator(textView);

        System.out.println("=== NORMAL TRANSCRIPT ===");
        System.out.println(controller.requestTranscriptFromCanvas("U100", textView));

        System.out.println("=== DECORATED TRANSCRIPT ===");
        System.out.println(controller.requestTranscriptFromCanvas("U100", honorTextView));

        System.out.println("=== GRAPHICAL VIEW ===");
        System.out.println(controller.requestTranscriptFromAsap("G200", chartView));

        System.out.println("=== STATISTICAL VIEW ===");
        System.out.println(controller.requestTranscriptFromAsap("T400", statisticsView));

        TuitionCalculatorVisitor tuitionCalculator = new TuitionCalculatorVisitor();
        System.out.println("=== TUITION BY STUDENT TYPE ===");
        for (Student student : model.getStudents()) {
            BigDecimal tuition = controller.calculateTuition(student.getId(), tuitionCalculator);
            System.out.printf("%-25s (%s): $%,.2f%n",
                    student.getName(), student.getClass().getSimpleName(), tuition);
        }
    }

    private static void addGrades(
            RegistrationController controller,
            String studentId,
            double softwareDesign,
            double algorithms,
            double databases) {
        controller.receiveGradeFromCanvas(studentId, "Software Design", softwareDesign);
        controller.receiveGradeFromCanvas(studentId, "Algorithms", algorithms);
        controller.receiveGradeFromCanvas(studentId, "Databases", databases);
    }
}
