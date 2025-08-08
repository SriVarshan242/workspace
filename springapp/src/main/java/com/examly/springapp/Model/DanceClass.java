package com.examly.springapp.Model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "dance_classes")
public class DanceClass {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    // Functional Req: Each class is created by an instructor (User with role INSTRUCTOR)
    @ManyToOne
    @JoinColumn(name = "instructor_id", nullable = false)
    private User instructor;

    // Functional Req: Class should have a title and description
    @Column(name = "class_name", nullable = false, length = 100)
    private String className;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    // Functional Req: Support for different class levels
    @Enumerated(EnumType.STRING)
    @Column(name = "level", nullable = false)
    private Level level;

    // Functional Req: Specify dance style (e.g., Hip Hop, Ballet)
    @Column(name = "dance_style", length = 50)
    private String danceStyle;

    // Functional Req: Scheduling support
    @Column(name = "start_time", nullable = false)
    private LocalDateTime startTime;

    @Column(name = "end_time", nullable = false)
    private LocalDateTime endTime;

    // Functional Req: Capacity limit for the class
    @Column(name = "capacity", nullable = false)
    private Integer capacity;

    // Functional Req: For both in-person and virtual sessions
    @Column(name = "location", length = 255)
    private String location;

    @Column(name = "is_virtual", nullable = false)
    private boolean isVirtual = false;

    // Functional Req: Track current status of the class
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private Status status = Status.SCHEDULED;

    // Functional Req: For auditing/analytics
    @Column(name = "created_date", nullable = false)
    private LocalDateTime createdDate = LocalDateTime.now();

    // --- Getters and Setters ---

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public User getInstructor() { return instructor; }

    public void setInstructor(User instructor) { this.instructor = instructor; }

    public String getClassName() { return className; }

    public void setClassName(String className) { this.className = className; }

    public String getDescription() { return description; }

    public void setDescription(String description) { this.description = description; }

    public Level getLevel() { return level; }

    public void setLevel(Level level) { this.level = level; }

    public String getDanceStyle() { return danceStyle; }

    public void setDanceStyle(String danceStyle) { this.danceStyle = danceStyle; }

    public LocalDateTime getStartTime() { return startTime; }

    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }

    public LocalDateTime getEndTime() { return endTime; }

    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }

    public Integer getCapacity() { return capacity; }

    public void setCapacity(Integer capacity) { this.capacity = capacity; }

    public String getLocation() { return location; }

    public void setLocation(String location) { this.location = location; }

    public boolean isVirtual() { return isVirtual; }

    public void setVirtual(boolean virtual) { isVirtual = virtual; }

    public Status getStatus() { return status; }

    public void setStatus(Status status) { this.status = status; }

    public LocalDateTime getCreatedDate() { return createdDate; }

    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }
}

