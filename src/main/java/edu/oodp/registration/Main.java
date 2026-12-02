package edu.oodp.registration;

import java.math.BigDecimal;
import java.util.Scanner;

public final class Main {
    private final Scanner input = new Scanner(System.in);
    private final RegistrationController controller = new RegistrationController(new RegistrationModel(), new TuitionCalculator());
    private final CanvasGateway canvas = new CanvasGateway(controller);
    private final ASAPGateway asap = new ASAPGateway(controller);

    public static void main(String[] args) { new Main().run(); }

    private void run() {
        System.out.println("Student Registration System");
        while (true) {
            System.out.println("\n1. Register student\n2. Canvas: submit grade\n3. Request transcript\n4. Calculate tuition\n5. Set tuition rate\n0. Exit");
            switch (readInt("Select: ", 0, 5)) {
                case 0 -> { System.out.println("Goodbye."); return; }
                case 1 -> perform(this::registerStudent);
                case 2 -> perform(this::submitGrade);
                case 3 -> perform(this::requestTranscript);
                case 4 -> perform(this::calculateTuition);
                case 5 -> perform(this::setTuitionRate);
                default -> throw new IllegalStateException("Unexpected menu choice.");
            }
        }
    }

    private void perform(Runnable action) {
        try { action.run(); }
        catch (IllegalArgumentException | IllegalStateException e) { System.out.println("Error: " + e.getMessage()); }
    }

    private void registerStudent() {
        StudentFactory[] factories = { new UndergraduateStudentFactory(), new GraduateStudentFactory(), new GraderFactory(), new TeachingAssistantFactory() };
        System.out.println("1. Undergraduate  2. Graduate  3. Grader  4. Teaching assistant");
        StudentFactory factory = factories[readInt("Student type: ", 1, 4) - 1];
        Student student = controller.registerStudent(factory, readText("Student ID: "), readText("Name: "));
        System.out.println("Registered " + student.name() + " as " + student.type() + ".");
    }

    private void submitGrade() {
        String id = readText("Student ID: ");
        String courseCode = readText("Course code: ");
        BigDecimal grade = readDecimal("Numeric grade from Canvas: ");
        canvas.submitGrade(id, courseCode, grade);
        System.out.println("Grade recorded.");
    }

    private void requestTranscript() {
        System.out.println("Request source: 1. Student via Canvas  2. Management via ASAP");
        int source = readInt("Source: ", 1, 2);
        String id = readText("Student ID: ");
        TranscriptView view = switch (readInt("View: 1. Text list  2. Graphical chart  3. Statistics report: ", 1, 3)) {
            case 1 -> new TextTranscriptView();
            case 2 -> new ChartTranscriptView();
            default -> new StatisticsReportView();
        };
        boolean honor = readInt("Mark as honor student for this print? 1. Yes  2. No: ", 1, 2) == 1;
        if (source == 1) canvas.requestTranscript(id, view, honor);
        else asap.requestTranscript(id, view, honor);
    }

    private void calculateTuition() {
        String id = readText("Student ID: ");
        BigDecimal amount = controller.calculateTuition(id);
        System.out.println("Tuition amount: " + amount.toPlainString());
    }

    private void setTuitionRate() {
        StudentType[] types = StudentType.values();
        for (int i = 0; i < types.length; i++) System.out.println((i + 1) + ". " + types[i]);
        StudentType type = types[readInt("Student type: ", 1, types.length) - 1];
        BigDecimal amount = readDecimal("Tuition amount for " + type + ": ");
        controller.setTuitionRate(type, amount);
        System.out.println("Rate saved for this session.");
    }

    private String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = input.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("A value is required.");
        }
    }

    private int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(input.nextLine().trim());
                if (value >= min && value <= max) return value;
            } catch (NumberFormatException ignored) { }
            System.out.println("Enter a number from " + min + " to " + max + ".");
        }
    }

    private BigDecimal readDecimal(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                BigDecimal value = new BigDecimal(input.nextLine().trim());
                if (value.signum() >= 0) return value;
            } catch (NumberFormatException ignored) { }
            System.out.println("Enter a numeric value zero or greater.");
        }
    }
}
