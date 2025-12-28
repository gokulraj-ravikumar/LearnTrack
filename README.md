# LearnTrack - Student & Course Management System

## Project Description 
LearnTrack is a console-based application designed to manage the core aspects of an educational institution. It allows administrators to manage Students, Courses, and Enrollments through a menu-driven interface. The project demonstrates core Java fundamentals including OOP principles, Collections, and Exception Handling.

## How to Compile and Run
1. **Prerequisites:** Ensure Java Development Kit (JDK) 21 (or 17+) is installed.
2. **Compile:**
   Open your terminal/command prompt in the `src` directory and run:
   ```bash
   javac com/airtribe/learntrack/Main.java
   ```
3. Run: From the src directory, run:
    ```bash
   java com.airtribe.learntrack.Main
   ```
   
## Class Diagram
```mermaid
classDiagram
    class Person {
        <<abstract>>
        #int id
        #String firstName
        #String lastName
        #String email
        +Person(firstName, lastName)
        #getDisplayName() String
    }

    class Student {
        -String batch
        -boolean active
        +Student(firstName, lastName, batch, active)
        +toString() String
        +isActive() boolean
        +setActive(boolean)
    }

    class Trainer {
        -String specialization
        +Trainer(firstName, lastName, email, specialization)
        +getSpecialization() String
    }

    class Course {
        -int id
        -String courseName
        -String description
        -int durationInWeeks
        -boolean active
        +Course(name, desc, duration, active)
        +toString() String
        +isActive() boolean
        +setActive(boolean)
    }

    class Enrollment {
        -int id
        -int studentId
        -int courseId
        -LocalDate enrollmentDate
        -EnrollmentStatus status
        +Enrollment(studentId, courseId, date, status)
        +toString() String
        +setStatus(EnrollmentStatus)
    }

    %% Enums
    class EnrollmentStatus {
        <<enumeration>>
        ACTIVE
        COMPLETED
        CANCELLED
    }

    %% Repositories (Store Entities)
    class StudentRepository {
        -List~Student~ studentDatabase
        +save(Student)
        +findAll() List~Student~
        +findById(int) Student
    }
    class CourseRepository {
        -List~Course~ courseDatabase
        +save(Course)
        +findAll() List~Course~
        +findById(int) Course
    }
    class EnrollmentRepository {
        -List~Enrollment~ enrollmentDatabase
        +save(Enrollment)
        +findAll() List~Enrollment~
        +findById(int) Enrollment
    }

    %% Services (Use Repositories)
    class StudentService {
        -StudentRepository studentRepository
        +addStudent()
        +getAllStudents()
        +getStudentById()
        +deactivateStudent()
    }
    class CourseService {
        -CourseRepository courseRepository
        +addCourse()
        +getAllCourses()
        +getCourseById()
        +setCourseStatus()
    }
    class EnrollmentService {
        -EnrollmentRepository enrollmentRepository
        +enrollStudent()
        +getEnrollmentsByStudent()
        +updateEnrollmentStatus()
    }

    %% Relationships
    Person <|-- Student : Extends
    Person <|-- Trainer : Extends
    
    StudentService --> StudentRepository : Uses
    CourseService --> CourseRepository : Uses
    EnrollmentService --> EnrollmentRepository : Uses

    StudentRepository o-- Student : Stores
    CourseRepository o-- Course : Stores
    EnrollmentRepository o-- Enrollment : Stores

    Enrollment ..> EnrollmentStatus : Uses
    
    %% Logical links (since Enrollment uses IDs)
    Enrollment ..> Student : Refers to (via ID)
    Enrollment ..> Course : Refers to (via ID)
```

