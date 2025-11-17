package com.example.EventManagementSystem.mapper;

import org.mapstruct.Mapper;

import com.example.EventManagementSystem.dto.BookingRequestDTO;
import com.example.EventManagementSystem.dto.BookingResponseDTO;
import com.example.EventManagementSystem.entity.Booking;

@Mapper(componentModel = "spring")
public interface BookingMapper {
    Booking toEntity(BookingRequestDTO dto);
    BookingResponseDTO toDTO(Booking entity);
}