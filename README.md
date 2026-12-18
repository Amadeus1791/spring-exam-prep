# Spring Certified Professional: exam prep

Slides and code for the course.

## Contents

- `slides/`: the slides as PDF
- `code/`: one Maven module per chapter
- `exams/`: the mock exams, with a fillable answer sheet on the last page, and their answer keys (`..._Key.pdf`)
- `study-guide/`: the study guide for the exam

## Running the code

1. Open `code/pom.xml` in IntelliJ as a project.
2. Use JDK 21.
3. Run the `Main` class of an example. In a Boot example, run its application class and send the requests of its `requests.http`.
4. In chapter 4.1 the examples are tests: run the test class.

Each slide with code names its package in the tab, for example `ex07_stereotype`.
The examples (`exNN`) follow the order of the slides.
The exam questions are in the `questions` package (`qN`).
