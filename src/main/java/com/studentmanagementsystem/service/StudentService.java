package com.studentmanagementsystem.service;

import com.studentmanagementsystem.model.Department;
import com.studentmanagementsystem.model.Student;
import com.studentmanagementsystem.repository.DepartmentRepository;
import com.studentmanagementsystem.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final DepartmentRepository departmentRepository;

    public StudentService(StudentRepository studentRepository, DepartmentRepository departmentRepository) {
        this.studentRepository = studentRepository;
        this.departmentRepository = departmentRepository;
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
    public Student addStudent(Student student, Integer deptId) {
        Department dept = departmentRepository.findById(deptId)
                .orElseThrow(() -> new RuntimeException("Department not found"));

        student.setDepartment(dept);

        return studentRepository.save(student);
    }

    // Update existing student
    public Student updateStudent(int id, Student data, Integer deptId) {
        Student existing = studentRepository.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setName(data.getName());
        existing.setEmail(data.getEmail());
        existing.setPhone(data.getPhone());
        existing.setGender(data.getGender());
        existing.setDob(data.getDob());
        existing.setAddress(data.getAddress());
        existing.setCourse(data.getCourse());

        if (deptId != null) {
            Department dept = departmentRepository.findById(deptId)
                    .orElseThrow(() -> new RuntimeException("Department not found"));
            existing.setDepartment(dept);
        }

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
