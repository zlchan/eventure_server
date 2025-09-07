package com.example.eventure.vm;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class EventVM {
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
    private List<String> tags;
    private String timezone;
    private boolean registrationRequired;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
