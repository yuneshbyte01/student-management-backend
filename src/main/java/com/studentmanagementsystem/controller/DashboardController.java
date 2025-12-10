package com.studentmanagementsystem.controller;

import com.studentmanagementsystem.service.DashboardService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    // GET Summary Stats (totalStudents, totalDepartments)
    @GetMapping("/stats")
    public ResponseEntity<?> getStats() {
        try {
            Map<String, Long> stats = dashboardService.getStats();
            return ResponseEntity.ok(stats);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to load stats: " + e.getMessage());
        }
    }

    // GET Students per department
    @GetMapping("/students-per-department")
    public ResponseEntity<?> getStudentsPerDepartment() {
        try {
            List<Map<String, Object>> result = dashboardService.getStudentsPerDepartment();
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to load department-wise data: " + e.getMessage());
        }
    }
}
