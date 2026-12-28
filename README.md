# University Course Management System

Object-Oriented Programming · Assignment 2 · Option 25

Shapagat Myrzash

This Java console program extends the Assignment 1 catalog. It models four fictional courses at Astana IT University. Each course has one code, one professor and a meeting place.

## Run with JDK 21

Open the project folder in IntelliJ IDEA, select JDK 21, mark `src` as the Sources Root and run `Main.main()`. To build and run from the project folder in a terminal, use the following commands.

```shell
javac -d out src/*.java test/*.java
java -cp out Main
java -cp out CourseSystemTest
java -cp out CatalogTest
```

The two test programs print `12 checks passed.` and `25 catalog checks passed.` No external libraries are required.

## What the demo shows

| Operation | Expected result |
| --- | --- |
| Print the catalog | Four courses worth 17 credits in total |
| Look up `ma102` | Calculus 2, taught online via Teams |
| Search titles for `programming` | Object-Oriented Programming and Web Programming |
| Filter by Computer Science | CS201 and CS210, based on each professor's department |
| Sort by credits | MA101, CS201, MA102, CS210. The two five-credit courses appear in alphabetical order. |
| Add another `cs201` | The catalog rejects the duplicate and keeps the original campus course. |
| Raise Calculus 2 from four to five credits | The new total is 18. |

## Design

- **Abstraction and inheritance.** The abstract `Course` class stores shared state and declares `meetingPlace()`. A `CampusCourse` stores a room, and an `OnlineCourse` stores a platform.
- **Polymorphism.** The catalog loops over `Course` references. Inside `Course.toString()`, Java chooses the appropriate `meetingPlace()` implementation at runtime.
- **Encapsulation.** `University` owns a private list. Each query returns an unmodifiable result list or an `Optional<Course>` for a single lookup. The course objects remain shared. A credit update changes the next total, and the setter rejects zero or negative values.
- **Search, filter and sort.** Code lookup matches a whole code. Title search matches part of a title. Department filtering uses an exact department name. All three ignore case and surrounding spaces. Sorting preserves the catalog's insertion order and breaks credit ties by title and then code.

## Equality and hashing

Each class uses the same fields for `equals()` and `hashCode()`. These fields stay fixed for the lifetime of the object.

| Class | Identity in this model | Example |
| --- | --- | --- |
| Course | Trimmed, uppercase course code | CS201 and cs201 represent the same catalog entry, even across delivery modes. |
| Professor | Staff ID | A professor can transfer departments and keep the same ID. |
| University | Name and city | Adding a course leaves the university's identity unchanged. |

The catalog uses `List.contains()` to check for duplicates. `CatalogTest` also places a course in a `HashSet`, changes its credits and professor, and checks that an equal course can still be found.
