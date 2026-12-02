package com.oodp.registration.gui;

import com.oodp.registration.controller.RegistrationController;
import com.oodp.registration.decorator.HonorStudentTranscriptDecorator;
import com.oodp.registration.domain.Student;
import com.oodp.registration.factory.GraderStudentCreator;
import com.oodp.registration.factory.GraduateStudentCreator;
import com.oodp.registration.factory.TeachingAssistantStudentCreator;
import com.oodp.registration.factory.UndergraduateStudentCreator;
import com.oodp.registration.model.RegistrationModel;
import com.oodp.registration.view.GraphicalTranscriptView;
import com.oodp.registration.view.StatisticalTranscriptView;
import com.oodp.registration.view.TextTranscriptView;
import com.oodp.registration.view.TranscriptOutput;
import com.oodp.registration.visitor.TuitionCalculatorVisitor;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.math.BigDecimal;
import java.util.Locale;

public final class RegistrationGui extends JFrame {
    private static final Color NAVY = new Color(23, 50, 77);
    private static final Color BLUE = new Color(37, 99, 235);
    private static final Color SURFACE = new Color(244, 247, 251);
    private static final String TEXT_CARD = "text";
    private static final String CHART_CARD = "chart";

    private final RegistrationModel model;
    private final RegistrationController controller;
    private final TuitionCalculatorVisitor tuitionCalculator = new TuitionCalculatorVisitor();

    private final JComboBox<StudentOption> studentSelector = new JComboBox<>();
    private final JComboBox<RequestSource> requestSelector = new JComboBox<>(RequestSource.values());
    private final JComboBox<ViewMode> viewSelector = new JComboBox<>(ViewMode.values());
    private final JCheckBox honorStudentCheckBox = new JCheckBox("Honor student");
    private final JTextField courseField = new JTextField();
    private final JTextField scoreField = new JTextField();
    private final JLabel tuitionValue = new JLabel("Not calculated");
    private final JLabel statusLabel = new JLabel("Ready");
    private final JTextArea transcriptArea = new JTextArea();
    private final GradeChartPanel chartPanel = new GradeChartPanel();
    private final CardLayout outputCards = new CardLayout();
    private final JPanel outputPanel = new JPanel(outputCards);

    public RegistrationGui(RegistrationModel model, RegistrationController controller) {
        super("Student Registration System");
        this.model = model;
        this.controller = controller;

        configureWindow();
        setContentPane(buildContent());
        populateStudents();
        displayTranscript();
    }

    public static void launch() {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
                // Swing's cross-platform look and feel remains available.
            }

            RegistrationModel model = new RegistrationModel();
            RegistrationController controller = new RegistrationController(model);
            seedDemoData(controller);
            new RegistrationGui(model, controller).setVisible(true);
        });
    }

    private void configureWindow() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(980, 650));
        setSize(1120, 720);
        setLocationRelativeTo(null);
    }

    private JPanel buildContent() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(SURFACE);
        root.add(buildHeader(), BorderLayout.NORTH);
        root.add(buildControls(), BorderLayout.WEST);
        root.add(buildOutput(), BorderLayout.CENTER);
        root.add(buildStatusBar(), BorderLayout.SOUTH);
        return root;
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBackground(NAVY);
        header.setBorder(BorderFactory.createEmptyBorder(18, 24, 16, 24));

        JLabel title = new JLabel("Student Registration System");
        title.setForeground(Color.WHITE);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 25f));
        JLabel subtitle = new JLabel("Transcript processing with MVC, Factory Method, Visitor, and Decorator");
        subtitle.setForeground(new Color(205, 218, 232));
        subtitle.setFont(subtitle.getFont().deriveFont(13f));

        header.add(title);
        header.add(Box.createVerticalStrut(4));
        header.add(subtitle);
        return header;
    }

    private JPanel buildControls() {
        JPanel controls = new JPanel();
        controls.setLayout(new BoxLayout(controls, BoxLayout.Y_AXIS));
        controls.setBackground(Color.WHITE);
        controls.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 0, 1, new Color(220, 226, 234)),
                BorderFactory.createEmptyBorder(18, 18, 18, 18)));
        controls.setPreferredSize(new Dimension(310, 560));

        controls.add(sectionTitle("Transcript request"));
        controls.add(labeledControl("Student", studentSelector));
        controls.add(labeledControl("Request source", requestSelector));
        controls.add(labeledControl("View", viewSelector));
        honorStudentCheckBox.setBackground(Color.WHITE);
        honorStudentCheckBox.setAlignmentX(LEFT_ALIGNMENT);
        controls.add(honorStudentCheckBox);
        controls.add(Box.createVerticalStrut(10));

        JButton displayButton = primaryButton("Display transcript");
        displayButton.addActionListener(event -> displayTranscript());
        controls.add(displayButton);
        controls.add(Box.createVerticalStrut(18));
        controls.add(new JSeparator());
        controls.add(Box.createVerticalStrut(16));

        controls.add(sectionTitle("Tuition visitor"));
        tuitionValue.setFont(tuitionValue.getFont().deriveFont(Font.BOLD, 18f));
        tuitionValue.setForeground(NAVY);
        tuitionValue.setAlignmentX(LEFT_ALIGNMENT);
        controls.add(tuitionValue);
        controls.add(Box.createVerticalStrut(8));
        JButton tuitionButton = secondaryButton("Calculate tuition");
        tuitionButton.addActionListener(event -> calculateTuition());
        controls.add(tuitionButton);
        controls.add(Box.createVerticalStrut(18));
        controls.add(new JSeparator());
        controls.add(Box.createVerticalStrut(16));

        controls.add(sectionTitle("Feed grade from Canvas"));
        controls.add(buildGradeForm());
        controls.add(Box.createVerticalGlue());

        studentSelector.addActionListener(event -> {
            tuitionValue.setText("Not calculated");
            displayTranscript();
        });
        viewSelector.addActionListener(event -> displayTranscript());
        requestSelector.addActionListener(event -> displayTranscript());
        honorStudentCheckBox.addActionListener(event -> displayTranscript());
        return controls;
    }

    private JPanel buildGradeForm() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setAlignmentX(LEFT_ALIGNMENT);
        form.setMaximumSize(new Dimension(Integer.MAX_VALUE, 130));

        GridBagConstraints constraints = new GridBagConstraints();
        constraints.fill = GridBagConstraints.HORIZONTAL;
        constraints.weightx = 1.0;
        constraints.gridx = 0;
        constraints.insets = new Insets(4, 0, 4, 0);

        constraints.gridy = 0;
        form.add(new JLabel("Course"), constraints);
        constraints.gridy = 1;
        form.add(courseField, constraints);
        constraints.gridy = 2;
        form.add(new JLabel("Score (0-100)"), constraints);
        constraints.gridy = 3;
        form.add(scoreField, constraints);
        constraints.gridy = 4;
        constraints.insets = new Insets(8, 0, 0, 0);
        JButton addGradeButton = secondaryButton("Add grade");
        addGradeButton.addActionListener(event -> addGrade());
        form.add(addGradeButton, constraints);
        return form;
    }

    private JPanel buildOutput() {
        transcriptArea.setEditable(false);
        transcriptArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        transcriptArea.setMargin(new Insets(22, 22, 22, 22));
        transcriptArea.setBackground(Color.WHITE);

        JScrollPane textScrollPane = new JScrollPane(transcriptArea);
        textScrollPane.setBorder(BorderFactory.createEmptyBorder());
        JScrollPane chartScrollPane = new JScrollPane(chartPanel);
        chartScrollPane.setBorder(BorderFactory.createEmptyBorder());

        outputPanel.setBackground(Color.WHITE);
        outputPanel.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        outputPanel.add(textScrollPane, TEXT_CARD);
        outputPanel.add(chartScrollPane, CHART_CARD);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(SURFACE);
        wrapper.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        wrapper.add(outputPanel, BorderLayout.CENTER);
        return wrapper;
    }

    private JPanel buildStatusBar() {
        JPanel statusBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 18, 7));
        statusBar.setBackground(new Color(235, 240, 246));
        statusLabel.setForeground(new Color(72, 84, 98));
        statusBar.add(statusLabel);
        return statusBar;
    }

    private void populateStudents() {
        for (Student student : model.getStudents()) {
            studentSelector.addItem(new StudentOption(student));
        }
    }

    private void displayTranscript() {
        Student student = selectedStudent();
        if (student == null) {
            return;
        }

        ViewMode mode = (ViewMode) viewSelector.getSelectedItem();
        boolean honorStudent = honorStudentCheckBox.isSelected();
        if (mode == ViewMode.GRAPHICAL_CHART) {
            TranscriptOutput printableOutput = decorateIfNeeded(new GraphicalTranscriptView(), honorStudent);
            String printableTranscript = requestTranscript(student, printableOutput);
            chartPanel.showTranscript(student, honorStudent, selectedRequestSource().label);
            chartPanel.getAccessibleContext().setAccessibleDescription(printableTranscript);
            outputCards.show(outputPanel, CHART_CARD);
        } else {
            TranscriptOutput output = mode == ViewMode.TEXTUAL_LIST
                    ? new TextTranscriptView()
                    : new StatisticalTranscriptView();
            transcriptArea.setText(requestTranscript(student, decorateIfNeeded(output, honorStudent)));
            transcriptArea.setCaretPosition(0);
            outputCards.show(outputPanel, TEXT_CARD);
        }

        statusLabel.setText("Displayed " + mode + " for " + student.getName());
    }

    private TranscriptOutput decorateIfNeeded(TranscriptOutput output, boolean honorStudent) {
        return honorStudent ? new HonorStudentTranscriptDecorator(output) : output;
    }

    private String requestTranscript(Student student, TranscriptOutput output) {
        if (selectedRequestSource() == RequestSource.STUDENT_CANVAS) {
            return controller.requestTranscriptFromCanvas(student.getId(), output);
        }
        return controller.requestTranscriptFromAsap(student.getId(), output);
    }

    private void calculateTuition() {
        Student student = selectedStudent();
        if (student == null) {
            return;
        }
        BigDecimal tuition = controller.calculateTuition(student.getId(), tuitionCalculator);
        tuitionValue.setText(String.format(Locale.US, "$%,.2f", tuition));
        statusLabel.setText("Calculated tuition for " + student.getName() + " using TuitionVisitor");
    }

    private void addGrade() {
        Student student = selectedStudent();
        if (student == null) {
            return;
        }

        try {
            String courseName = courseField.getText().trim();
            double score = Double.parseDouble(scoreField.getText().trim());
            controller.receiveGradeFromCanvas(student.getId(), courseName, score);
            courseField.setText("");
            scoreField.setText("");
            displayTranscript();
            statusLabel.setText("Canvas grade added for " + student.getName());
        } catch (NumberFormatException exception) {
            showInputError("Enter a numeric score between 0 and 100.");
        } catch (IllegalArgumentException exception) {
            showInputError(exception.getMessage());
        }
    }

    private void showInputError(String message) {
        JOptionPane.showMessageDialog(this, message, "Invalid grade", JOptionPane.ERROR_MESSAGE);
        statusLabel.setText("Grade was not added");
    }

    private Student selectedStudent() {
        StudentOption option = (StudentOption) studentSelector.getSelectedItem();
        return option == null ? null : option.student;
    }

    private RequestSource selectedRequestSource() {
        RequestSource source = (RequestSource) requestSelector.getSelectedItem();
        return source == null ? RequestSource.STUDENT_CANVAS : source;
    }

    private static JLabel sectionTitle(String text) {
        JLabel label = new JLabel(text);
        label.setFont(label.getFont().deriveFont(Font.BOLD, 15f));
        label.setForeground(NAVY);
        label.setAlignmentX(LEFT_ALIGNMENT);
        label.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));
        return label;
    }

    private static JPanel labeledControl(String labelText, JComboBox<?> control) {
        JPanel panel = new JPanel(new BorderLayout(0, 4));
        panel.setBackground(Color.WHITE);
        panel.setAlignmentX(LEFT_ALIGNMENT);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 58));
        JLabel label = new JLabel(labelText);
        label.setHorizontalAlignment(SwingConstants.LEFT);
        panel.add(label, BorderLayout.NORTH);
        panel.add(control, BorderLayout.CENTER);
        return panel;
    }

    private static JButton primaryButton(String text) {
        JButton button = new JButton(text);
        button.setBackground(BLUE);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setAlignmentX(LEFT_ALIGNMENT);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        return button;
    }

    private static JButton secondaryButton(String text) {
        JButton button = new JButton(text);
        button.setFocusPainted(false);
        button.setAlignmentX(LEFT_ALIGNMENT);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
        return button;
    }

    private static void seedDemoData(RegistrationController controller) {
        controller.registerStudent(new UndergraduateStudentCreator(), "U100", "Avery Johnson");
        controller.registerStudent(new GraduateStudentCreator(), "G200", "Morgan Lee");
        controller.registerStudent(new GraderStudentCreator(), "R300", "Jordan Smith");
        controller.registerStudent(new TeachingAssistantStudentCreator(), "T400", "Casey Patel");

        addGrades(controller, "U100", 94.0, 88.0, 91.0);
        addGrades(controller, "G200", 89.0, 93.0, 86.0);
        addGrades(controller, "R300", 85.0, 90.0, 87.0);
        addGrades(controller, "T400", 96.0, 92.0, 94.0);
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

    private enum RequestSource {
        STUDENT_CANVAS("Student request via Canvas"),
        MANAGEMENT_ASAP("Management request via ASAP");

        private final String label;

        RequestSource(String label) {
            this.label = label;
        }

        @Override
        public String toString() {
            return label;
        }
    }

    private enum ViewMode {
        TEXTUAL_LIST("Textual list"),
        GRAPHICAL_CHART("Graphical chart"),
        STATISTICAL_REPORT("Statistical report");

        private final String label;

        ViewMode(String label) {
            this.label = label;
        }

        @Override
        public String toString() {
            return label;
        }
    }

    private record StudentOption(Student student) {
        @Override
        public String toString() {
            String type = student.getClass().getSimpleName().replace("Student", "");
            return student.getName() + " (" + type + ")";
        }
    }
}
