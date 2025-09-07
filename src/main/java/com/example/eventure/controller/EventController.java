package com.example.eventure.controller;

import com.example.eventure.dto.EventDto;
import com.example.eventure.entities.Event;
import com.example.eventure.entities.User;
import com.example.eventure.mapper.EventMapper;
import com.example.eventure.repositories.EventRepository;
import com.example.eventure.repositories.UserRepository;
import com.example.eventure.services.FileStorageService;
import com.example.eventure.vm.EventVM;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/events")
public class EventController {

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private FileStorageService fileStorageService;

    @PostMapping
    public ResponseEntity<EventVM> createEvent(@Valid @RequestBody EventDto dto) {
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        Event saved = eventRepository.save(EventMapper.toEntity(dto, user));
        return new ResponseEntity<>(EventMapper.toVM(saved), HttpStatus.CREATED);
    }

    @GetMapping
    public Page<EventVM> getAllEvent(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Boolean isPublic,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<Event> events;

        if (category != null && isPublic != null) {
            events = eventRepository.findByCategoryAndIsPublic(category, isPublic, pageable);
        } else if (category != null) {
            events = eventRepository.findByCategory(category, pageable);
        } else if (isPublic != null) {
            events = eventRepository.findByIsPublic(isPublic, pageable);
        } else {
            events = eventRepository.findAll(pageable);
        }

        return events.map(EventMapper::toVM);
    }

    @GetMapping("/{eventId}")
    public ResponseEntity<EventVM> getEventById(@PathVariable Long eventId) {
        return eventRepository.findById(eventId)
                .map(event -> ResponseEntity.ok().body(EventMapper.toVM(event)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{eventId}")
    public ResponseEntity<EventVM> updateEvent(@PathVariable Long eventId,@Valid @RequestBody EventDto dto, Principal principal) {
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        return eventRepository.findById(eventId)
                .map(existing -> {
                    Event updatedEvent = EventMapper.toEntity(dto, user);
                    updatedEvent.setId(existing.getId());
                    updatedEvent.setCreatedAt(existing.getCreatedAt());
                    Event saved = eventRepository.save(updatedEvent);
                    return ResponseEntity.ok(EventMapper.toVM(saved));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{eventId}")
    public ResponseEntity<Void> deleteEvent(@PathVariable Long eventId, Principal principal) {
        Optional<Event> eventOpt = eventRepository.findById(eventId);

        if (eventOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Event event = eventOpt.get();

        if (!event.getUser().getUsername().equals(principal.getName())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        eventRepository.deleteById(eventId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/my-events")
    public ResponseEntity<Page<EventVM>> getMyEvents(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Principal principal) {

        User user = userRepository.findByUsername(principal.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Pageable pageable = PageRequest.of(page, size, Sort.by("eventDateTime").descending());
        Page<Event> events = eventRepository.findByUserId(user.getId(), pageable);

        Page<EventVM> response = events.map(EventMapper::toVM);
        return ResponseEntity.ok(response);
    }

}
