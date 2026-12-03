package com.airtribe.learntrack;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.constants.MenuOptions;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Person;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;

import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static final StudentRepository studentRepository =
            new StudentRepository();

    private static final CourseRepository courseRepository =
            new CourseRepository();

    private static final EnrollmentRepository enrollmentRepository =
            new EnrollmentRepository();

    private static final StudentService studentService =
            new StudentService(studentRepository);

    private static final CourseService courseService =
            new CourseService(courseRepository);

    private static final EnrollmentService enrollmentService =
            new EnrollmentService(
                    studentRepository,
                    courseRepository,
                    enrollmentRepository
            );

    public static void main(String[] args) {

        System.out.println(AppConstants.WELCOME_MESSAGE);

        boolean running = true;

        while (running) {

            displayMenu();

            try {

                int choice = readInt("Enter your choice: ");

                switch (choice) {

                    case MenuOptions.ADD_STUDENT:
                        addStudent();
                        break;

                    case MenuOptions.VIEW_STUDENTS:
                        viewStudents();
                        break;

                    case MenuOptions.SEARCH_STUDENT:
                        searchStudent();
                        break;

                    case MenuOptions.UPDATE_STUDENT:
                        updateStudent();
                        break;

                    case MenuOptions.DEACTIVATE_STUDENT:
                        deactivateStudent();
                        break;

                    case MenuOptions.ADD_COURSE:
                        addCourse();
                        break;

                    case MenuOptions.VIEW_COURSES:
                        viewCourses();
                        break;

                    case MenuOptions.ACTIVATE_COURSE:
                        activateCourse();
                        break;

                    case MenuOptions.DEACTIVATE_COURSE:
                        deactivateCourse();
                        break;

                    case MenuOptions.ENROLL_STUDENT:
                        enrollStudent();
                        break;

                    case MenuOptions.VIEW_STUDENT_ENROLLMENTS:
                        viewStudentEnrollments();
                        break;

                    case MenuOptions.COMPLETE_ENROLLMENT:
                        completeEnrollment();
                        break;

                    case MenuOptions.CANCEL_ENROLLMENT:
                        cancelEnrollment();
                        break;

                    case MenuOptions.EXIT:
                        running = false;
                        break;

                    default:
                        System.out.println(AppConstants.INVALID_OPTION);
                }

            } catch (NumberFormatException e) {

                System.out.println(AppConstants.INVALID_NUMBER);

            } catch (EntityNotFoundException | InvalidInputException e) {

                System.out.println("Error: " + e.getMessage());
            } catch (NoSuchElementException e) {
                running = false;
            }
        }

        System.out.println(AppConstants.EXIT_MESSAGE);
        scanner.close();
    }

    private static void displayMenu() {

        System.out.println("\n================================");
        System.out.println("           LEARNTRACK");
        System.out.println("================================");

        System.out.println("\nSTUDENT MANAGEMENT");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student");
        System.out.println("4. Update Student");
        System.out.println("5. Deactivate Student");

        System.out.println("\nCOURSE MANAGEMENT");
        System.out.println("6. Add Course");
        System.out.println("7. View All Courses");
        System.out.println("8. Activate Course");
        System.out.println("9. Deactivate Course");

        System.out.println("\nENROLLMENT MANAGEMENT");
        System.out.println("10. Enroll Student");
        System.out.println("11. View Student Enrollments");
        System.out.println("12. Complete Enrollment");
        System.out.println("13. Cancel Enrollment");

        System.out.println("\n0. Exit");
        System.out.println("================================");
    }

    private static String readString(String message) {

        System.out.print(message);

        return scanner.nextLine().trim();
    }

    private static int readInt(String message) {

        return Integer.parseInt(readString(message));
    }

    private static void addStudent() {

        String firstName = readString("Enter first name: ");
        String lastName = readString("Enter last name: ");
        String email = readString("Enter email (optional): ");
        String batch = readString("Enter batch: ");

        Student student;

        if (email.isEmpty()) {
            student = studentService.addStudent(
                    firstName, lastName, batch
            );
        } else {
            student = studentService.addStudent(
                    firstName, lastName, email, batch
            );
        }

        System.out.println("Student added successfully.");
        System.out.println("Student ID: " + student.getId());
    }

    private static void viewStudents() {

        ArrayList<Student> students = studentService.listStudents();

        if (students.isEmpty()) {
            System.out.println(AppConstants.NO_STUDENTS);
            return;
        }

        for (Student student : students) {
            displayStudent(student);
        }
    }

    private static void searchStudent() {

        int id = readInt("Enter student ID: ");

        Student student = studentService.findStudentById(id);

        displayStudent(student);
    }

    private static void updateStudent() {

        int id = readInt("Enter student ID: ");

        String firstName = readString("Enter new first name: ");
        String lastName = readString("Enter new last name: ");
        String email = readString("Enter new email: ");
        String batch = readString("Enter new batch: ");

        studentService.updateStudent(
                id, firstName, lastName, email, batch
        );

        System.out.println("Student updated successfully.");
    }

    private static void deactivateStudent() {

        int id = readInt("Enter student ID: ");

        studentService.removeStudent(id);

        System.out.println("Student deactivated successfully.");
    }

    private static void displayStudent(Student student) {

        Person person = student;

        System.out.println("\n----------------------------");
        System.out.println("ID: " + person.getId());
        System.out.println("Name: " + person.displayName());
        System.out.println("Email: " + person.getEmail());
        System.out.println("Status: "
                + (student.isActive() ? "ACTIVE" : "INACTIVE"));
        System.out.println("----------------------------");
    }

    private static void addCourse() {

        String courseName = readString("Enter course name: ");
        String description = readString("Enter description: ");
        int duration = readInt("Enter duration in weeks: ");

        Course course = courseService.addCourse(
                courseName, description, duration
        );

        System.out.println("Course added successfully.");
        System.out.println("Course ID: " + course.getId());
    }

    private static void viewCourses() {

        ArrayList<Course> courses = courseService.listCourses();

        if (courses.isEmpty()) {
            System.out.println(AppConstants.NO_COURSES);
            return;
        }

        for (Course course : courses) {
            displayCourse(course);
        }
    }

    private static void activateCourse() {

        int id = readInt("Enter course ID: ");

        courseService.activateCourse(id);

        System.out.println("Course activated successfully.");
    }

    private static void deactivateCourse() {

        int id = readInt("Enter course ID: ");

        courseService.deactivateCourse(id);

        System.out.println("Course deactivated successfully.");
    }

    private static void displayCourse(Course course) {

        System.out.println("\n----------------------------");
        System.out.println("ID: " + course.getId());
        System.out.println("Course Name: " + course.getCourseName());
        System.out.println("Description: " + course.getDescription());
        System.out.println("Duration: "
                + course.getDurationInWeeks() + " weeks");
        System.out.println("Status: "
                + (course.isActive() ? "ACTIVE" : "INACTIVE"));
        System.out.println("----------------------------");
    }

    private static void enrollStudent() {

        int studentId = readInt("Enter student ID: ");
        int courseId = readInt("Enter course ID: ");

        Enrollment enrollment = enrollmentService.enrollStudent(
                studentId, courseId
        );

        System.out.println("Student enrolled successfully.");
        System.out.println("Enrollment ID: " + enrollment.getId());
    }

    private static void viewStudentEnrollments() {

        int studentId = readInt("Enter student ID: ");

        ArrayList<Enrollment> enrollments =
                enrollmentService.findEnrollmentsByStudentId(studentId);

        if (enrollments.isEmpty()) {
            System.out.println(AppConstants.NO_ENROLLMENTS);
            return;
        }

        for (Enrollment enrollment : enrollments) {
            displayEnrollment(enrollment);
        }
    }

    private static void completeEnrollment() {

        int id = readInt("Enter enrollment ID: ");

        enrollmentService.completeEnrollment(id);

        System.out.println("Enrollment completed successfully.");
    }

    private static void cancelEnrollment() {

        int id = readInt("Enter enrollment ID: ");

        enrollmentService.cancelEnrollment(id);

        System.out.println("Enrollment cancelled successfully.");
    }

    private static void displayEnrollment(Enrollment enrollment) {

        Student student = studentService.findStudentById(
                enrollment.getStudentId()
        );

        Course course = courseService.findCourseById(
                enrollment.getCourseId()
        );

        System.out.println("\n----------------------------");
        System.out.println("Enrollment ID: " + enrollment.getId());
        System.out.println("Student ID: " + enrollment.getStudentId());
        System.out.println("Student Name: "
                + student.getFirstName() + " " + student.getLastName());
        System.out.println("Course ID: " + enrollment.getCourseId());
        System.out.println("Course Name: " + course.getCourseName());
        System.out.println("Enrollment Date: " + enrollment.getDate());
        System.out.println("Status: " + enrollment.getStatus());
        System.out.println("----------------------------");
    }
}
