package com.example.eventure.repositories;

import com.example.eventure.entities.Event;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {

    Page<Event> findByCategory(String category, Pageable pageable);

    Page<Event> findByIsPublic(Boolean isPublic, Pageable pageable);

    Page<Event> findByCategoryAndIsPublic(String category, Boolean isPublic, Pageable pageable);

    Page<Event> findByUserId(Integer userId, Pageable pageable);
}

