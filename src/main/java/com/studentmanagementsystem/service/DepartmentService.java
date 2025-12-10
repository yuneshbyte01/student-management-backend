package com.studentmanagementsystem.service;

import com.studentmanagementsystem.model.Department;
import com.studentmanagementsystem.repository.DepartmentRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    // Get all departments
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }

    // Get department by ID
    public Department getDepartmentById(int id) {
        return departmentRepository.findById(id).orElse(null);
    }

    // Add a new department
    public Department addDepartment(Department department) {
        return departmentRepository.save(department);
    }

    // Update department
    public Department updateDepartment(int id, Department data) {
        Department existing = departmentRepository.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setName(data.getName());

        return departmentRepository.save(existing);
    }

    // Delete department
    public void deleteDepartment(int id) {
        if (!departmentRepository.existsById(id)) return;
        departmentRepository.deleteById(id);
    }
}
