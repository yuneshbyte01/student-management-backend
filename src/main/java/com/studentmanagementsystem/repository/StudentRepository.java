package com.studentmanagementsystem.repository;

import com.studentmanagementsystem.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Integer> {

    @Query("SELECT s FROM Student s WHERE " +
            "LOWER(s.name) LIKE %:keyword% OR " +
            "LOWER(s.email) LIKE %:keyword% OR " +
            "LOWER(s.course) LIKE %:keyword%")
    List<Student> search(@Param("keyword") String keyword);

}
