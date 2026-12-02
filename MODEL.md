# Student Registration System — Class Model

```mermaid
classDiagram
    class StudentUser {
        <<actor>>
    }
    class Management {
        <<actor>>
    }
    class Canvas {
        <<external system>>
    }
    class ASAP {
        <<external system>>
    }
    class CanvasGateway {
        +submitGrade(studentId, courseCode, grade) void
        +requestTranscript(studentId, view, honor) void
    }
    class ASAPGateway {
        +requestTranscript(studentId, view, honor) void
    }

    class RegistrationController {
        <<controller>>
        +registerStudent(studentId, name, factory) Student
        +receiveCanvasGrade(studentId, courseCode, grade) void
        +requestTranscript(studentId, view, honor) void
        +calculateTuition(studentId) Decimal
        +setTuitionRate(type, amount) void
    }
    class RegistrationModel {
        <<model>>
        -students Map~String, Student~
        +addStudent(student) void
        +findStudent(studentId) Student
        +recordGrade(studentId, courseCode, grade) void
    }

    class Student {
        <<abstract>>
        -studentId String
        -name String
        -transcript Transcript
        +studentId() String
        +name() String
        +transcript() Transcript
        +type() StudentType
        +accept(visitor) Decimal
        +isHonorStudent() Boolean
    }
    class StudentType {
        <<enumeration>>
        UNDERGRADUATE
        GRADUATE
        GRADER
        TEACHING_ASSISTANT
    }
    class UndergraduateStudent
    class GraduateStudent
    class Grader
    class TeachingAssistant

    class Transcript {
        -courseGrades List~CourseGrade~
        +addGrade(courseCode, grade) void
        +calculateStatistics() TranscriptStatistics
    }
    class CourseGrade {
        +courseCode String
        +grade Decimal
    }
    class TranscriptStatistics {
        +gradeCount Integer
        +averageGrade Decimal
    }

    class StudentFactory {
        <<abstract>>
        +createStudent(studentId, name) Student
    }
    class UndergraduateStudentFactory {
        +createStudent(studentId, name) UndergraduateStudent
    }
    class GraduateStudentFactory {
        +createStudent(studentId, name) GraduateStudent
    }
    class GraderFactory {
        +createStudent(studentId, name) Grader
    }
    class TeachingAssistantFactory {
        +createStudent(studentId, name) TeachingAssistant
    }

    class StudentVisitor {
        <<interface>>
        +visitUndergraduate(student) Decimal
        +visitGraduate(student) Decimal
        +visitGrader(student) Decimal
        +visitTeachingAssistant(student) Decimal
    }
    class TuitionCalculator {
        +setRate(type, amount) void
        +calculate(student) Decimal
        +visitUndergraduate(student) Decimal
        +visitGraduate(student) Decimal
        +visitGrader(student) Decimal
        +visitTeachingAssistant(student) Decimal
    }

    class TranscriptView {
        <<interface>>
        +display(student) void
    }
    class TextTranscriptView
    class ChartTranscriptView
    class StatisticsReportView
    class HonorStudentDecorator {
        -wrappedStudent Student
        +isHonorStudent() Boolean
    }

    Student <|-- UndergraduateStudent
    Student <|-- GraduateStudent
    Student <|-- Grader
    Student <|-- TeachingAssistant
    Student *-- Transcript
    Transcript *-- "0..*" CourseGrade
    Transcript ..> TranscriptStatistics : calculates

    StudentFactory <|-- UndergraduateStudentFactory
    StudentFactory <|-- GraduateStudentFactory
    StudentFactory <|-- GraderFactory
    StudentFactory <|-- TeachingAssistantFactory
    UndergraduateStudentFactory ..> UndergraduateStudent : creates
    GraduateStudentFactory ..> GraduateStudent : creates
    GraderFactory ..> Grader : creates
    TeachingAssistantFactory ..> TeachingAssistant : creates

    StudentVisitor <|.. TuitionCalculator
    Student ..> StudentVisitor : accepts

    TranscriptView <|.. TextTranscriptView
    TranscriptView <|.. ChartTranscriptView
    TranscriptView <|.. StatisticsReportView
    Student <|-- HonorStudentDecorator
    HonorStudentDecorator o--> Student : wraps

    RegistrationController --> RegistrationModel : reads and updates
    RegistrationController ..> StudentFactory : creates students
    RegistrationController ..> TranscriptView : displays transcript
    RegistrationController ..> TuitionCalculator : calculates tuition
    RegistrationModel o-- "0..*" Student : stores
    Student --> StudentType
    Canvas --> CanvasGateway
    CanvasGateway --> RegistrationController
    ASAP --> ASAPGateway
    ASAPGateway --> RegistrationController
    StudentUser --> Canvas : requests transcript
    Management --> ASAP : requests transcript
```

Canvas supplies grades and carries student transcript requests; ASAP carries management transcript requests. The controller sends requests to the model and selected view. A transcript can be displayed as a text list, a graphical chart, or a statistical report. Wrapping a student with `HonorStudentDecorator` adds the honor-student designation for that print request.

The four concrete factories implement Factory Method, and `TuitionCalculator` implements Visitor with one operation for each student subtype. This model is implemented as a Java console application with an in-memory model and a Swing chart view. Grade scale, tuition rates, and external Canvas/ASAP API details are unspecified by the project description; the app accepts numeric grades as supplied and lets the operator configure tuition amounts for each type.
