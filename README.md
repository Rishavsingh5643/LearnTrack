
# LearnTrack – Student & Course Management System

## Project Description

LearnTrack is a Core Java console application for managing students, courses and enrollments.

The application allows users to add, view, search, update and deactivate students, manage courses, enroll students in courses, and complete or cancel enrollments.

All data is stored in memory using `ArrayList`.

## How to Compile and Run in IntelliJ IDEA

1. Open the LearnTrack project in IntelliJ IDEA.
2. Configure OpenJDK 26 as the Project SDK.
3. Ensure the `src` directory is marked as Sources Root.
4. Navigate to `src/com/airtribe/learntrack/Main.java`.
5. Click **Build → Build Project** to compile the application.
6. Run the `main()` method in `Main.java`.
7. Select the desired option from the console menu.
8. Enter `0` to exit the application.

## Class Diagram

```mermaid
classDiagram
    class Person {
        -int id
        -String firstName
        -String lastName
        -String email
        +displayName() String
    }

    class Student {
        -String batch
        -boolean active
        +displayName() String
    }

    class Course {
        -int id
        -String courseName
        -String description
        -int durationInWeeks
        -boolean active
    }

    class Enrollment {
        -int id
        -int studentId
        -int courseId
        -LocalDate date
        -EnrollmentStatus status
    }

    class EnrollmentStatus {
        <<enumeration>>
        ACTIVE
        COMPLETED
        CANCELLED
    }

    class StudentRepository {
        +save()
        +findById()
        +findAll()
    }

    class CourseRepository {
        +save()
        +findById()
        +findAll()
    }

    class EnrollmentRepository {
        +save()
        +findById()
        +findByStudentId()
    }

    class StudentService {
        +addStudent()
        +listStudents()
        +findStudentById()
        +updateStudent()
        +removeStudent()
    }

    class CourseService {
        +addCourse()
        +listCourses()
        +findCourseById()
        +activateCourse()
        +deactivateCourse()
    }

    class EnrollmentService {
        +enrollStudent()
        +findEnrollmentById()
        +findEnrollmentsByStudentId()
        +completeEnrollment()
        +cancelEnrollment()
    }

    class IdGenerator {
        +getNextStudentId()
        +getNextCourseId()
        +getNextEnrollmentId()
    }

    class InputValidator {
        +validateNotEmpty()
        +validateEmail()
        +validatePositive()
    }

    class EntityNotFoundException
    class InvalidInputException
    class MenuOptions
    class AppConstants

    class Main {
        +main(String[] args)
    }

    Person <|-- Student

    Enrollment --> EnrollmentStatus
    Enrollment ..> Student : studentId
    Enrollment ..> Course : courseId

    StudentRepository o-- Student
    CourseRepository o-- Course
    EnrollmentRepository o-- Enrollment

    StudentService --> StudentRepository
    CourseService --> CourseRepository
    EnrollmentService --> EnrollmentRepository
    EnrollmentService --> StudentRepository
    EnrollmentService --> CourseRepository

    StudentService ..> IdGenerator
    CourseService ..> IdGenerator
    EnrollmentService ..> IdGenerator

    StudentService ..> InputValidator
    CourseService ..> InputValidator
    EnrollmentService ..> InputValidator

    StudentService ..> EntityNotFoundException
    CourseService ..> EntityNotFoundException
    EnrollmentService ..> EntityNotFoundException
    InputValidator ..> InvalidInputException

    Main --> StudentService
    Main --> CourseService
    Main --> EnrollmentService
    Main ..> MenuOptions
    Main ..> AppConstants
    Main ..> EntityNotFoundException
    Main ..> InvalidInputException
```
