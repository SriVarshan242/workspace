package com.examly.springapp.Controller;

import com.examly.springapp.Model.*;
import com.examly.springapp.Service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    @PostMapping
    public ResponseEntity<Notification> create(@RequestBody Notification notification) {
        return ResponseEntity.ok(notificationService.createNotification(notification));
    }

    @GetMapping
    public ResponseEntity<List<Notification>> getAll() {
        return ResponseEntity.ok(notificationService.getAllNotifications());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        Optional<Notification> optional = notificationService.getNotificationById(id);
        return optional.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Notification updated) {
        Optional<Notification> optional = notificationService.getNotificationById(id);
        if (optional.isEmpty()) return ResponseEntity.notFound().build();

        Notification existing = optional.get();
        existing.setUser(updated.getUser());
        existing.setMessage(updated.getMessage());
        existing.setType(updated.getType());
        existing.setRead(updated.isRead());
        existing.setCreatedDate(updated.getCreatedDate());

        return ResponseEntity.ok(notificationService.updateNotification(existing));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        notificationService.deleteNotification(id);
        return ResponseEntity.ok("Notification deleted successfully.");
    }
}
