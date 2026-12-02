# Approach 2 Development Log

This file records how the application was decomposed and provides an honest starting point for the final
report. Add every later prompt, revision, elapsed time, and observation as development continues.

## AI agent

- Agent: OpenAI Codex
- Language requested: Java
- Development approach: separate pattern components followed by integration

## Actual user prompt history

1. `Can you help me with approach 2?`
2. `Okay great. Make a branch on this repo and call it shruthi aproach two, and make it in Java [repository link]`
3. `Can you help make a gui?`

The second prompt initiated this implementation. The repository branch is named `shruthi-aproach-two`
because Git branch names cannot contain spaces. The spelling follows the requested name.

## Component decomposition

| Part | Pattern or responsibility | Implementation | Verification |
| --- | --- | --- | --- |
| 1 | Shared domain | `Student`, concrete student types, `Grade`, `Transcript` | Input validation and integration tests |
| 2 | Factory Method | `StudentCreator` and four concrete creators | `FactoryMethodTest` |
| 3 | Visitor | `TuitionVisitor`, `TuitionCalculatorVisitor`, and `Student.accept` | `TuitionVisitorTest` |
| 4 | Decorator | `TranscriptOutputDecorator`, `HonorStudentTranscriptDecorator` | `HonorStudentDecoratorTest` |
| 5 | MVC | `RegistrationModel`, `RegistrationController`, and three views | `MvcIntegrationTest` |
| 6 | Integration | `RegistrationApplication` | Executable JAR demonstration |
| 7 | Swing GUI | `RegistrationGui`, `GradeChartPanel` | Component rendering test and executable GUI |

## Development metrics to maintain

Record these values during every future change instead of estimating them at the end.

| Date | Part | Prompt or change | Time spent | Tests | Notes |
| --- | --- | --- | --- | --- | --- |
| 2026-12-02 | Initial implementation | User prompt 2 above | _Add measured team time_ | `mvn test` | Initial Java implementation |
| 2026-12-02 | GUI | User prompt 3 above | _Add measured team time_ | `mvn test` | Swing controls and graphical chart |

## Assumptions requiring instructor or team confirmation

- The assignment specifies different tuition by student type but supplies no tuition values. The current
  values are demonstration assumptions and are configurable.
- The graphical transcript is a console bar chart. Replace it with a GUI chart only if the instructor
  requires a graphical user interface.
- Canvas and ASAP are represented as request/input paths rather than live external service integrations.

## Final report measurements

Before submission, add:

- total time for each part;
- every changed prompt and why it changed;
- functionality percentage for the complete product;
- reliability, availability, and usability assessments;
- prompt-understandability scores per agent; and
- the team's overall feeling of development control.
