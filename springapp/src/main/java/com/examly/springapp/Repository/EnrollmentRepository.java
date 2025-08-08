package com.examly.springapp.Repository;

import com.examly.springapp.Model.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
}
