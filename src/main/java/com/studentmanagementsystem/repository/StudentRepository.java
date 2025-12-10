package com.studentmanagementsystem.repository;

import com.studentmanagementsystem.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Integer> {

    @Query("""
    SELECT s FROM Student s
    WHERE
        LOWER(s.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
        LOWER(s.email) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
        LOWER(s.phone) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
        LOWER(s.address) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
        LOWER(CAST(s.course AS string)) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
        LOWER(CAST(s.gender AS string)) LIKE LOWER(CONCAT('%', :keyword, '%'))
    """)
    List<Student> search(@Param("keyword") String keyword);

}
