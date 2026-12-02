# Student Registration System

Java console application for student registration and transcript processing. It models the MVC, Factory Method, Visitor, and Decorator patterns from the project brief.

## Run

Requires Java 17 or newer. From the project directory, run:

```sh
sh run.sh
```

The application compiles into the ignored `out/` directory and starts an interactive menu.

## Features

- Register undergraduate, graduate, grader, and teaching assistant students.
- Record numeric grades through the Canvas input flow. A new grade for the same course replaces the current one.
- Request a transcript as a text list, a Swing bar chart, or a statistics report through the student/Canvas or management/ASAP flow.
- Mark a student as an honor student for one transcript print.
- Configure tuition amounts by student type and calculate a student's amount using the Visitor pattern.

The model stores students and grades in memory for the current run. Canvas and ASAP are represented by local menu flows; no external services are connected. Tuition amounts must be entered by the operator because the brief does not specify rates. Grades are numeric values as received; no scale conversion is assumed.

See [MODEL.md](MODEL.md) for the class diagram.
