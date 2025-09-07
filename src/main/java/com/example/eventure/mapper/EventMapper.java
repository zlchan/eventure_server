package com.example.eventure.mapper;

import com.example.eventure.dto.EventDto;
import com.example.eventure.entities.Event;
import com.example.eventure.entities.User;
import com.example.eventure.vm.EventVM;

public class EventMapper {
    public static Event toEntity(EventDto dto, User user) {
        Event event = new Event();
        event.setTitle(dto.getTitle());
        event.setDescription(dto.getDescription());
        event.setEventDateTime(dto.getEventDateTime());
        event.setLocation(dto.getLocation());
        event.setCategory(dto.getCategory());
        event.setStatus(dto.getStatus());
        event.setPublic(dto.getIsPublic());
        event.setImageUrl(dto.getImageUrl());
        event.setCapacity(dto.getCapacity());
        event.setTags(dto.getTags());
        event.setTimezone(dto.getTimezone());
        event.setRegistrationRequired(dto.getRegistrationRequired());
        event.setUser(user);
        return event;
    }

    public static EventVM toVM(Event event) {
        EventVM vm = new EventVM();
        vm.setId(event.getId());
        vm.setTitle(event.getTitle());
        vm.setDescription(event.getDescription());
        vm.setEventDateTime(event.getEventDateTime());
        vm.setLocation(event.getLocation());
        vm.setCategory(event.getCategory());
        vm.setStatus(event.getStatus());
        vm.setPublic(event.isPublic());
        vm.setImageUrl(event.getImageUrl());
        vm.setCapacity(event.getCapacity());
        vm.setTags(event.getTags());
        vm.setTimezone(event.getTimezone());
        vm.setRegistrationRequired(event.isRegistrationRequired());
        vm.setCreatedAt(event.getCreatedAt());
        vm.setUpdatedAt(event.getUpdatedAt());
        return vm;
    }
}
