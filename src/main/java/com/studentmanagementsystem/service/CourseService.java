package com.studentmanagementsystem.service;

import com.studentmanagementsystem.model.Course;
import com.studentmanagementsystem.repository.CourseRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    // Get all courses
    public List<Course> getAllCourses() {
        return courseRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }

    // Get course by ID
    public Course getCourseById(int id) {
        return courseRepository.findById(id).orElse(null);
    }

    // Add a new course
    public Course addCourse(Course course) {
        return courseRepository.save(course);
    }

    // Update course
    public Course updateCourse(int id, Course data) {
        Course existing = courseRepository.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setName(data.getName());
        existing.setDescription(data.getDescription());
        existing.setDuration(data.getDuration());
        existing.setFees(data.getFees());
        existing.setDepartment(data.getDepartment());

        return courseRepository.save(existing);
    }

    // Delete course
    public void deleteCourse(int id) {
        if (!courseRepository.existsById(id)) return;
        courseRepository.deleteById(id);
    }
}
