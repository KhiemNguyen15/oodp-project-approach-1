# Student Registration System - Approach 2

Java implementation of the CS 4773 project using component-by-component development and integration.

## Requirements

- Java 17 or newer
- Maven 3.9 or newer

## Run the tests

```bash
mvn clean test
```

## Run the GUI

```bash
mvn package
java -jar target/student-registration-system-1.0.0.jar
```

The Swing application provides:

- student selection for all four Factory Method student types;
- student/Canvas and management/ASAP request paths;
- textual, graphical, and statistical transcript displays;
- an optional honor-student decorator;
- tuition calculation through the visitor; and
- grade entry through the simulated Canvas path.

The graphical view is a responsive Swing bar chart rather than an ASCII-only chart.

## Run the console demonstration

```bash
java -jar target/student-registration-system-1.0.0.jar --console
```

The application also selects the console demonstration automatically in a headless environment.

## Design-pattern mapping

### MVC

- Model: `RegistrationModel`, `Student`, `Transcript`, and `Grade`
- Controller: `RegistrationController`
- Views: `TextTranscriptView`, `GraphicalTranscriptView`, and `StatisticalTranscriptView`
- Student requests are labeled as coming through Canvas.
- Management requests are labeled as coming through ASAP.
- Grades are fed through `receiveGradeFromCanvas`.

### Factory Method

`StudentCreator` declares the factory method. Four concrete creators construct the four supported student
types: undergraduate, graduate, grader, and teaching assistant.

### Visitor

Each concrete `Student` implements `accept(TuitionVisitor)`. `TuitionCalculatorVisitor` holds the tuition
rules outside the student classes.

### Decorator

All transcript views implement `TranscriptOutput`. `HonorStudentTranscriptDecorator` wraps any view and
adds the honor-student designation without changing the view or student classes.

## Tuition assumption

The assignment does not provide tuition values. The demonstration therefore uses clearly identified flat
sample amounts:

| Student type | Sample tuition |
| --- | ---: |
| Undergraduate | $12,000.00 |
| Graduate | $15,000.00 |
| Grader | $6,000.00 |
| Teaching assistant | $4,500.00 |

The values are constructor-configurable in `TuitionCalculatorVisitor` and can be replaced when official
rules are provided.

## Project structure

```text
src/main/java/com/oodp/registration/
|-- app/         executable demonstration
|-- controller/  MVC controller
|-- decorator/   honor-student decorator
|-- domain/      students, grades, and transcripts
|-- factory/     Factory Method creators
|-- gui/         Swing interface and graphical transcript chart
|-- model/       MVC model
|-- view/        textual, graphical, and statistical views
`-- visitor/     tuition visitor
```

The development and prompt record is in [`docs/approach-2-development-log.md`](docs/approach-2-development-log.md).
