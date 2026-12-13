# University Course Management System

Object-Oriented Programming • Assignment 1 • Option 25

Shapagat Myrzash

This Java console program lists two courses, compares their credits and instructors, and updates the credit total after a course changes. The professor names, teaching assignments and credit values are fictional examples.

## Run with JDK 21

Open the project folder in IntelliJ IDEA, select JDK 21, mark `src` as the Sources Root if needed, and run `Main.main()`. Alternatively, run these commands from the project folder.

```shell
javac -d out src/*.java
java -cp out Main
```

## Console output

```text
UNIVERSITY COURSE MANAGEMENT SYSTEM
Astana IT University (Astana)
  Object-Oriented Programming | 5 credits | Aida Omarova (Computer Science)
  Calculus 2 | 4 credits | Dias Aliyev (Mathematics)
Total credits: 9

COMPARISONS
Do the professors work in the same department? false
Does Object-Oriented Programming have more credits than Calculus 2? true

COURSE UPDATE
Calculus 2: 4 -> 5 credits
Equal credits now? true
Updated total credits: 10
```

## How the classes work

- `Professor` stores a name and department. The comparison uses `equalsIgnoreCase` so that differences in capitalization do not affect the result.
- `Course` stores a title, a positive number of credits and a reference to a professor. Its constructor and setter use the same validation. The setter is final so a subclass cannot change that validation during construction.
- `University` keeps a private list of courses. Adding the same object twice has no effect. Two separately created courses with the same title can still be different objects.
- `Main` creates the objects and calls their methods. Each class overrides `toString()` to make its console output readable.

## Why the total changes

The university list holds a reference to the same Calculus 2 object as the variable `calculus`. Calling `calculus.setCredits(5)` updates that object. The next call to `getTotalCredits()` reads the current values and sums 5 + 5. No second update to the list is needed.

## Run the tests

```shell
javac -d out src/*.java test/*.java
java -cp out CourseSystemTest
```

The expected result is `12 checks passed.` The checks include empty and populated catalogs, comparisons, repeated additions, professor reassignment and invalid credit values.
