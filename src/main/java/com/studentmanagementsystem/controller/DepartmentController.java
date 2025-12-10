package com.studentmanagementsystem.controller;

import com.studentmanagementsystem.model.Department;
import com.studentmanagementsystem.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    // GET All Departments
    @GetMapping
    public ResponseEntity<?> getAllDepartments() {
        try {
            List<Department> departments = departmentService.getAllDepartments();
            return ResponseEntity.ok(departments);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to load departments: " + e.getMessage());
        }
    }

    // GET Department by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getDepartmentById(@PathVariable int id) {
        try {
            Department department = departmentService.getDepartmentById(id);
            if (department == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Department with ID " + id + " not found");
            }
            return ResponseEntity.ok(department);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error fetching department: " + e.getMessage());
        }
    }

    // POST Add Department
    @PostMapping
    public ResponseEntity<?> addDepartment(@Valid @RequestBody Department department) {
        try {
            Department saved = departmentService.addDepartment(department);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Failed to add department: " + e.getMessage());
        }
    }

    // PUT Update Department
    @PutMapping("/{id}")
    public ResponseEntity<?> updateDepartment(@PathVariable int id, @Valid @RequestBody Department data) {
        try {
            Department updated = departmentService.updateDepartment(id, data);
            if (updated == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Cannot update. Department with ID " + id + " not found");
            }
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Failed to update department: " + e.getMessage());
        }
    }

    // DELETE Remove Department
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteDepartment(@PathVariable int id) {
        try {
            departmentService.deleteDepartment(id);
            return ResponseEntity.ok("Department with ID " + id + " deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Failed to delete department: " + e.getMessage());
        }
    }
}
