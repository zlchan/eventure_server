package com.example.eventure.entities;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private LocalDateTime eventDateTime;
    private String location;
    private String category;
    private String status;
    private boolean isPublic;
    private String imageUrl;
    private Integer capacity;

    @ElementCollection
    private List<String> tags;

    private String timezone;
    private boolean registrationRequired;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @PrePersist // Triggered right before an entity is inserted
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    @PreUpdate // Triggered right before an entity is updated
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
