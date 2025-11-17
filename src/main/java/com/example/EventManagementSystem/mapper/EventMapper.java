package com.example.EventManagementSystem.mapper;

import org.mapstruct.Mapper;


import com.example.EventManagementSystem.dto.EventRequestDTO;
import com.example.EventManagementSystem.dto.EventResponseDTO;
import com.example.EventManagementSystem.entity.Event;

@Mapper(componentModel = "spring")
public interface EventMapper {
    Event toEntity(EventRequestDTO dto);
    EventResponseDTO toDTO(Event entity);
}