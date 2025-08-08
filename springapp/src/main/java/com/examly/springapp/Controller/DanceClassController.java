package com.examly.springapp.Controller;

import com.examly.springapp.Model.*;
import com.examly.springapp.Service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/classes")
public class DanceClassController {

    @Autowired
    private DanceClassService danceClassService;

    // Create a new class
    @PostMapping
    public ResponseEntity<DanceClass> create(@RequestBody DanceClass danceClass) {
        return ResponseEntity.ok(danceClassService.createClass(danceClass));
    }

    // Get all classes
    @GetMapping
    public ResponseEntity<List<DanceClass>> getAll() {
        return ResponseEntity.ok(danceClassService.getAllClasses());
    }

    // Get one class by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        Optional<DanceClass> optional = danceClassService.getClassById(id);
        return optional.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Update a class
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody DanceClass updatedClass) {
        Optional<DanceClass> optional = danceClassService.getClassById(id);
        if (optional.isEmpty()) return ResponseEntity.notFound().build();

        DanceClass existing = optional.get();

        existing.setClassName(updatedClass.getClassName());
        existing.setDescription(updatedClass.getDescription());
        existing.setLevel(updatedClass.getLevel());
        existing.setDanceStyle(updatedClass.getDanceStyle());
        existing.setStartTime(updatedClass.getStartTime());
        existing.setEndTime(updatedClass.getEndTime());
        existing.setCapacity(updatedClass.getCapacity());
        existing.setLocation(updatedClass.getLocation());
        existing.setVirtual(updatedClass.isVirtual());
        existing.setStatus(updatedClass.getStatus());

        return ResponseEntity.ok(danceClassService.updateClass(existing));
    }

    // Delete a class
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        danceClassService.deleteClass(id);
        return ResponseEntity.ok("Dance class deleted successfully.");
    }
}
