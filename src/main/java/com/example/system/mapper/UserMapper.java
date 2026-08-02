package com.example.system.mapper;

import com.example.system.dto.UserRequestDto;
import com.example.system.dto.UserResponseDto;
import com.example.system.entities.User;

public class UserMapper {
    public static User toEntity(UserRequestDto userRequestDto) {
        return new User(
            null, userRequestDto.getUsername(),
            userRequestDto.getEmail(),
            userRequestDto.getPassword(), null, null
        );
    }

    public static UserResponseDto toDto(User user) {
        return new UserResponseDto(
            user.getUsername(),
            user.getEmail()
        );
    }
}
