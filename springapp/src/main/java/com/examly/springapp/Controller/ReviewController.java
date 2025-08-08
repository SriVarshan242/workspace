package com.examly.springapp.Controller;

import com.examly.springapp.Model.*;
import com.examly.springapp.Service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    @PostMapping
    public ResponseEntity<Review> create(@RequestBody Review review) {
        return ResponseEntity.ok(reviewService.createReview(review));
    }

    @GetMapping
    public ResponseEntity<List<Review>> getAll() {
        return ResponseEntity.ok(reviewService.getAllReviews());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        Optional<Review> optional = reviewService.getReviewById(id);
        return optional.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Review updated) {
        Optional<Review> optional = reviewService.getReviewById(id);
        if (optional.isEmpty()) return ResponseEntity.notFound().build();

        Review existing = optional.get();
        existing.setClassObj(updated.getClassObj());
        existing.setStudent(updated.getStudent());
        existing.setRating(updated.getRating());
        existing.setReviewText(updated.getReviewText());
        existing.setReviewDate(updated.getReviewDate());
        existing.setApproved(updated.isApproved());

        return ResponseEntity.ok(reviewService.updateReview(existing));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        reviewService.deleteReview(id);
        return ResponseEntity.ok("Review deleted.");
    }
}
