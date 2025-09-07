package com.example.eventure.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class EventDto {
    @NotBlank
    private String title;

    @NotBlank
    private String description;

    @NotNull
    private LocalDateTime eventDateTime;

    @NotBlank
    private String location;

    @NotBlank
    private String category;

    @NotBlank
    private String status = "Draft";

    @NotNull
    private Boolean isPublic = true;

    private MultipartFile imageFile;
    private String imageUrl;

    @Min(1)
    private Integer capacity = 10; // Default value

    private List<String> tags;

    @NotBlank
    private String timezone;

    private Boolean registrationRequired = false; // Default value

    @NotNull
    private Integer userId;
}