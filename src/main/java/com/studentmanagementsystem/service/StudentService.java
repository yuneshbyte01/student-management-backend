package com.studentmanagementsystem.service;

import com.studentmanagementsystem.model.Student;
import com.studentmanagementsystem.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Get all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Get student by ID
    public Student getStudentById(int id) {
        return studentRepository.findById(id).orElse(null);
    }

    // Add new student
    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    // Update existing student
    public Student updateStudent(int id, Student data) {
        Student existing = studentRepository.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setName(data.getName());
        existing.setEmail(data.getEmail());
        existing.setCourse(data.getCourse());
        existing.setGender(data.getGender());
        existing.setDob(data.getDob());
        existing.setPhone(data.getPhone());
        existing.setAddress(data.getAddress());

        return studentRepository.save(existing);
    }

    // Delete student
    public void deleteStudent(int id) {
        if (!studentRepository.existsById(id)) return;
        studentRepository.deleteById(id);
    }

    // Search students by keyword
    public List<Student> search(String keyword) {
        return studentRepository.search(keyword.toLowerCase());
    }

    // Get paginated students
    public Page<Student> getPage(int page, int size) {
        return studentRepository.findAll(PageRequest.of(page, size));
    }
}
