package com.studentmanagementsystem.service;

import com.studentmanagementsystem.repository.DepartmentRepository;
import com.studentmanagementsystem.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class DashboardService {

    private final StudentRepository studentRepo;
    private final DepartmentRepository deptRepo;

    public DashboardService(StudentRepository studentRepo, DepartmentRepository deptRepo) {
        this.studentRepo = studentRepo;
        this.deptRepo = deptRepo;
    }

    public Map<String, Long> getStats() {
        Map<String, Long> stats = new HashMap<>();
        stats.put("totalStudents", studentRepo.count());
        stats.put("totalDepartments", deptRepo.count());
        return stats;
    }

    public List<Map<String, Object>> getStudentsPerDepartment() {
        List<Map<String, Object>> result = new ArrayList<>();

        deptRepo.findAll().forEach(dept -> {
            Map<String, Object> obj = new HashMap<>();
            obj.put("department", dept.getName());
            obj.put("count", dept.getStudents() != null ? dept.getStudents().size() : 0);

            result.add(obj);
        });

        return result;
    }
}
