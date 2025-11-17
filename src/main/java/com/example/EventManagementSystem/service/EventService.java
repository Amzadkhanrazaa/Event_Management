package com.example.EventManagementSystem.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.EventManagementSystem.dto.EventRequestDTO;
import com.example.EventManagementSystem.dto.EventResponseDTO;
import com.example.EventManagementSystem.entity.Event;
import com.example.EventManagementSystem.exception.ResourceNotFoundException;
import com.example.EventManagementSystem.mapper.EventMapper;
import com.example.EventManagementSystem.repository.EventRepository;

@Service
public class EventService {

	private final EventRepository eventRepository;
	private final EventMapper eventMapper;

	public EventService(EventRepository eventRepository, EventMapper eventMapper) {
		this.eventRepository = eventRepository;
		this.eventMapper = eventMapper;
	}

	public EventResponseDTO createEvent(EventRequestDTO dto) {
		Event event = eventMapper.toEntity(dto);
		Event savedEvent = eventRepository.save(event);
		return eventMapper.toDTO(savedEvent);
	}

	public List<EventResponseDTO> getAllEvents() {
		return eventRepository.findAll().stream().map(eventMapper::toDTO).toList();
	}

	public EventResponseDTO getEventById(Long id) {
		Event event = eventRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Event not found with id: " + id));
		return eventMapper.toDTO(event);
	}

	public EventResponseDTO updateEvent(Long id, EventRequestDTO updatedDto) {
		Event event = eventRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Event not found with id: " + id));

		event.setName(updatedDto.getName());
		event.setVenue(updatedDto.getVenue());
		event.setDate(updatedDto.getDate());
		event.setCapacity(updatedDto.getCapacity());

		Event updatedEvent = eventRepository.save(event);
		return eventMapper.toDTO(updatedEvent);
	}

	public void deleteEvent(Long id) {
		if (!eventRepository.existsById(id)) {
			throw new ResourceNotFoundException("Event not found with id: " + id);
		}
		eventRepository.deleteById(id);
	}
}