package com.examly.springapp.Repository;

import com.examly.springapp.Model.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewRepository extends JpaRepository<Review, Long> {
}
