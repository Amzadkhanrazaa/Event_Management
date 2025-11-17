package com.example.EventManagementSystem.mapper;

import org.mapstruct.Mapper;

import com.example.EventManagementSystem.dto.UserRequestDTO;
import com.example.EventManagementSystem.dto.UserResponseDTO;
import com.example.EventManagementSystem.entity.User;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toEntity(UserRequestDTO dto);
    UserResponseDTO toDTO(User entity);
}