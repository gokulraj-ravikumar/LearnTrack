package com.airtribe.learntrack;

import com.airtribe.learntrack.constants.MenuOptions;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.util.InputValidator;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static Scanner scan;
    private static StudentRepository studentRepository = new StudentRepository();
    private static CourseRepository courseRepository = new CourseRepository();
    private static EnrollmentRepository enrollmentRepository = new EnrollmentRepository();
    private static StudentService studentService = new StudentService(studentRepository);
    private static CourseService courseService = new CourseService(courseRepository);
    private static EnrollmentService enrollmentService = new EnrollmentService(enrollmentRepository);

    public static void main(String[] args) {
        scan = new Scanner(System.in);
        boolean running = true;

        welcomeMessage(MenuOptions.MAINMENU);

        while(running) {
            displayMenu(MenuOptions.MAINMENU);
            String input = scan.nextLine();

            try {
                int option = InputValidator.validateInteger(input, "Menu Option");
                InputValidator.validateRange(option, 1, 4, "Menu Option");

                switch (option) {
                    case 1 -> studentManagement();
                    case 2 -> courseManagement();
                    case 3 -> enrollmentManagement();
                    case 4 -> {
                        System.out.println("Exiting application...");
                        running = false;
                    }
                }
            } catch (InvalidInputException e) {
                System.out.println("x Error: " + e.getMessage());
            }
        }

    }

    // sub menus
    private static void studentManagement() {
        System.out.println("Inside Student Management");
        boolean running = true;

        welcomeMessage(MenuOptions.STUDENT);

        while(running) {
            displayMenu(MenuOptions.STUDENT);
            String input = scan.nextLine();

            try {
                int option = InputValidator.validateInteger(input, "Student Menu Option");
                InputValidator.validateRange(option, 1, 5, "Student Menu Option");

                switch (option) {
                    case 1 -> { // add new student
                        System.out.println();
                        System.out.println("=".repeat(45));
                        System.out.println("             ADD NEW STUDENT");
                        System.out.println("=".repeat(45));

                        System.out.println("Enter the following student's details...");

                        String firstName = getValidatedInput("First Name: ", val -> InputValidator.validateString(val, "First Name") );
                        String lastName = getValidatedInput("Last Name: ", val -> InputValidator.validateString(val, "Last Name") );
                        String email = getValidatedInput("Email: ", val -> InputValidator.validateEmail(val));
                        String batch = getValidatedInput("Batch (e.g. C17): ", val -> InputValidator.validateString(val, "Batch") );

                        studentService.addStudent(firstName, lastName, email, batch);
                        System.out.println("Student added successfully!");

                    }
                    case 2 -> {
                        System.out.println();
                        System.out.println("=".repeat(45));
                        System.out.println("             VIEW ALL STUDENTS");
                        System.out.println("=".repeat(45));

                        List<Student> students = studentService.getAllStudents();
                        if (students.isEmpty()) {
                            System.out.println("No students registered yet.");
                        } else {
                            students.forEach(System.out::println);
                        }
                    }
                    case 3 -> {
                        System.out.println();
                        System.out.println("=".repeat(45));
                        System.out.println("             SEARCH STUDENT BY ID");
                        System.out.println("=".repeat(45));

                        System.out.print("Enter Student Id to search: ");
                        String input3 = scan.nextLine();

                        try {
                            int id = InputValidator.validateInteger(input3, "Student Id");
                            Student s = studentService.getStudentById(id);
                            System.out.println("Found: " + s.getFirstName());
                        } catch (InvalidInputException | EntityNotFoundException e) {
                            System.out.println("x Error: " + e.getMessage());
                        }
                    }
                    case 4 -> {
                        System.out.println();
                        System.out.println("=".repeat(45));
                        System.out.println("         DEACTIVATE STUDENT BY ID");
                        System.out.println("=".repeat(45));

                        System.out.print("Enter Student Id to deactivate: ");
                        String input4 = scan.nextLine();

                        try {
                            int id = InputValidator.validateInteger(input4, "Student Id");
                            studentService.deactivateStudent(id);
                        } catch (InvalidInputException | EntityNotFoundException e) {
                            System.out.println("x Error: " + e.getMessage());
                        }

                    }
                    case 5 -> {
                        System.out.println("Exiting from student menu options...");
                        running = false;
                    }
                }
            } catch (InvalidInputException e) {
                System.out.println("x Error: " + e.getMessage());
            }
        }

    }

    private static void courseManagement() {
        boolean running = true;
        welcomeMessage(MenuOptions.COURSE);

        while (running) {
            displayMenu(MenuOptions.COURSE);
            String input = scan.nextLine();

            try {
                int option = InputValidator.validateInteger(input, "Course Menu Option");
                InputValidator.validateRange(option, 1, 4, "Course Menu Option");

                switch (option) {
                    case 1 -> { // Add new course
                        System.out.println();
                        System.out.println("=".repeat(45));
                        System.out.println("             ADD NEW COURSE");
                        System.out.println("=".repeat(45));

                        System.out.println("Enter the following course's details...");

                        String name = getValidatedInput("Course Name: ", v -> InputValidator.validateString(v, "Course Name"));
                        String desc = getValidatedInput("Description: ", v -> InputValidator.validateString(v, "Description"));
                        int dur = Integer.parseInt(getValidatedInput("Duration (weeks): ", v -> InputValidator.validateInteger(v, "Duration")));

                        courseService.addCourse(name, desc, dur);
                        System.out.println("[Success] Course registered successfully!");
                    }
                    case 2 -> { // View all courses
                        System.out.println();
                        System.out.println("=".repeat(45));
                        System.out.println("             VIEW ALL COURSES");
                        System.out.println("=".repeat(45));

                        List<Course> courses = courseService.getAllCourses();
                        if (courses.isEmpty()) {
                            System.out.println("No courses registered yet.");
                        } else {
                            courses.forEach(System.out::println);
                        }
                    }
                    case 3 -> { // Activate/Deactivate a course
                        System.out.println();
                        System.out.println("=".repeat(45));
                        System.out.println("        ACTIVATE / DEACTIVATEA COURSE");
                        System.out.println("=".repeat(45));

                        int id = Integer.parseInt(getValidatedInput("Enter Course ID: ", v -> InputValidator.validateInteger(v, "Course ID")));
                        System.out.print("Action (1-Activate, 2-Deactivate): ");
                        String action = scan.nextLine();

                        boolean status = action.equals("1");
                        courseService.setCourseStatus(id, status);
                        System.out.println("[Success] Course " + (status ? "Activated" : "Deactivated") + " successfully!");
                    }
                    case 4 -> {
                        System.out.println("Exiting from course menu options...");
                        running = false;
                    }
                }
            } catch (InvalidInputException | EntityNotFoundException e) {
                System.out.println("x Error: " + e.getMessage());
            }
        }
    }

    private static void enrollmentManagement() {
        boolean running = true;
        welcomeMessage(MenuOptions.ENROLLMENT);

        while (running) {
            displayMenu(MenuOptions.ENROLLMENT);
            String input = scan.nextLine();

            try {
                int option = InputValidator.validateInteger(input, "Enrollment Menu Option");
                InputValidator.validateRange(option, 1, 4, "Enrollment Menu Option");

                switch (option) {
                    case 1 -> { // Enroll a student in a course
                        System.out.println();
                        System.out.println("=".repeat(45));
                        System.out.println("     ENROLL STUDENT IN A COURSE");
                        System.out.println("=".repeat(45));

                        int sId = Integer.parseInt(getValidatedInput("Student ID: ", v -> InputValidator.validateInteger(v, "Student ID")));
                        int cId = Integer.parseInt(getValidatedInput("Course ID: ", v -> InputValidator.validateInteger(v, "Course ID")));

                        // Ensure both exist before proceeding
                        studentService.getStudentById(sId);
                        courseService.getCourseById(cId);

                        enrollmentService.enrollStudent(sId, cId);
                        System.out.println("[Success] Student enrolled in course successfully!");
                    }
                    case 2 -> { // View enrollments for a student
                        System.out.println();
                        System.out.println("=".repeat(45));
                        System.out.println("  VIEW ENROLLMENTS FOR STUDENT");
                        System.out.println("=".repeat(45));

                        int sId = Integer.parseInt(getValidatedInput("Enter Student ID: ", v -> InputValidator.validateInteger(v, "Student ID")));
                        List<Enrollment> list = enrollmentService.getEnrollmentsByStudent(sId);

                        if (list.isEmpty()) System.out.println("No enrollments found for this student.");
                        else list.forEach(System.out::println);
                    }
                    case 3 -> { // Mark enrollment as completed/cancelled
                        System.out.println();
                        System.out.println("=".repeat(45));
                        System.out.println("  UPDATE ENROLLMENT STATUS");
                        System.out.println("=".repeat(45));


                        int eId = Integer.parseInt(getValidatedInput("Enrollment ID: ", v -> InputValidator.validateInteger(v, "Enrollment ID")));
                        System.out.print("Update Status (1-COMPLETED, 2-CANCELLED): ");
                        String choice = scan.nextLine();

                        EnrollmentStatus newStatus = choice.equals("1") ? EnrollmentStatus.COMPLETED : EnrollmentStatus.CANCELLED;
                        enrollmentService.updateEnrollmentStatus(eId, newStatus);
                        System.out.println("[Success] Enrollment " + eId + " marked as " + newStatus + ".");
                    }
                    case 4 -> {
                        System.out.println("Exiting from enrollment menu options...");
                        running = false;
                    }
                }
            } catch (InvalidInputException | EntityNotFoundException e) {
                System.out.println("x Error: " + e.getMessage());
            }
        }
    }

    private static void welcomeMessage(MenuOptions option) {
        String mainMenu       = "| Welcome to LearnTrack [Student & Course Management System] |";
        String studentMenu    = "|           LearnTrack - Student Management System           |";
        String courseMenu     = "|           LearnTrack - Course Management System            |";
        String enrollmentMenu = "|           LearnTrack - Enrollment Management System        |";

        String value = switch(option) {
            case MAINMENU -> mainMenu;
            case STUDENT -> studentMenu;
            case COURSE -> courseMenu;
            case ENROLLMENT -> enrollmentMenu;
        };

        System.out.println("+------------------------------------------------------------+");
        System.out.println(value);
        System.out.println("+------------------------------------------------------------+\n");

    }

    private static void displayMenu(MenuOptions option) {
        String mainMenu = """
                +------------------------------------------------------------+
                |                    Main Menu                               |
                +------------------------------------------------------------+
                | 1 - Enter Student Management                               |
                | 2 - Enter Course Management                                |
                | 3 - Enter Enrollment Management                            |
                | 4 - Exit from application                                  |
                +------------------------------------------------------------+
                Enter your choice (1 to 4):\s""";

        String studentManagementMenu = """
                +------------------------------------------------------------+
                |              Student Management Menu                       |
                +------------------------------------------------------------+
                | 1 - Add New Student                                        |
                | 2 - View all Students                                      |
                | 3 - Search Student by ID                                   |
                | 4 - Deactivate a student                                   |
                | 5 - Exit from Student Menu                                 |
                +------------------------------------------------------------+
                Enter your choice (1 to 5):\s""";

        String courseManagementMenu = """
                +------------------------------------------------------------+
                |              Course Management Menu                        |
                +------------------------------------------------------------+
                | 1 - Add new Course                                         |
                | 2 - View all Courses                                       |
                | 3 - Activate/Deactivate a course                           |
                | 4 - Exit from Course Menu                                  |
                +------------------------------------------------------------+
                Enter your choice (1 to 4):\s""";

        String enrollmentManagementMenu = """
                +------------------------------------------------------------+
                |              Enrollment Management Menu                    |
                +------------------------------------------------------------+
                | 1 - Enroll a student in a course                           |
                | 2 - View enrollments for a student                         |
                | 3 - Mark enrollment as completed/cancelled                 |
                | 4 - Exit from Enrollment Menu                              |
                +------------------------------------------------------------+
                Enter your choice (1 to 4):\s""";

        String value = switch(option) {
            case MAINMENU -> mainMenu;
            case STUDENT -> studentManagementMenu;
            case COURSE -> courseManagementMenu;
            case ENROLLMENT -> enrollmentManagementMenu;
        };

        System.out.print(value);
    }

    // helper function for string input scanner
    private static String getValidatedInput(String prompt, ValidationTask task) {
        while (true) {
            System.out.print(prompt);
            String input = scan.nextLine();
            try {
                task.execute(input);
                return input;
            } catch (InvalidInputException e) {
                System.out.println("x Error: " + e.getMessage());
            }
        }
    }

    // Functional interface to pass the custom methods as validators
    @FunctionalInterface
    interface ValidationTask {
        void execute(String input) throws InvalidInputException;
    }
}