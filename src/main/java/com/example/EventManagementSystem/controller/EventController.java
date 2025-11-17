package com.example.EventManagementSystem.controller;

import com.example.EventManagementSystem.dto.EventRequestDTO;
import com.example.EventManagementSystem.dto.EventResponseDTO;
import com.example.EventManagementSystem.service.EventService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/events")
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    // ✅ Create Event
    @PostMapping
    public EventResponseDTO createEvent(@Valid @RequestBody EventRequestDTO eventRequestDTO) {
        return eventService.createEvent(eventRequestDTO);
    }

    // ✅ Get All Events
    @GetMapping
    public List<EventResponseDTO> getAllEvents() {
        return eventService.getAllEvents();
    }

    // ✅ Get Event by ID
    @GetMapping("/{id}")
    public EventResponseDTO getEventById(@PathVariable Long id) {
        return eventService.getEventById(id);
    }

    // ✅ Update Event
    @PutMapping("/{id}")
    public EventResponseDTO updateEvent(@PathVariable Long id,
                                        @Valid @RequestBody EventRequestDTO eventRequestDTO) {
        return eventService.updateEvent(id, eventRequestDTO);
    }

    // ✅ Delete Event
    @DeleteMapping("/{id}")
    public void deleteEvent(@PathVariable Long id) {
        eventService.deleteEvent(id);
    }
}