package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import java.util.ArrayList;

public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public Course addCourse(String courseName, String description,
                            int durationInWeeks) {

        InputValidator.validateNotEmpty(courseName, "Course name");
        InputValidator.validateNotEmpty(description, "Description");
        InputValidator.validatePositive(durationInWeeks, "Course duration");

        int id = IdGenerator.getNextCourseId();

        Course course = new Course(
                id, courseName, description, durationInWeeks, true
        );

        courseRepository.save(course);

        return course;
    }

    public ArrayList<Course> listCourses() {
        return courseRepository.findAll();
    }

    public Course findCourseById(int id) {

        InputValidator.validatePositive(id, "Course ID");

        Course course = courseRepository.findById(id);

        if (course == null) {
            throw new EntityNotFoundException(
                    "Course with ID " + id + " not found"
            );
        }

        return course;
    }

    public void activateCourse(int id) {

        Course course = findCourseById(id);

        course.setActive(true);
    }

    public void deactivateCourse(int id) {

        Course course = findCourseById(id);

        course.setActive(false);
    }
}
