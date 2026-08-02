package com.example.system.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.system.dto.UserRequestDto;
import com.example.system.dto.UserResponseDto;
import com.example.system.entities.User;
import com.example.system.mapper.UserMapper;

@Service
public class UserService {
    //list for store user
    List<User> userList = new ArrayList<>();

    public String createUser(UserRequestDto userRequestDto) {

        User user = UserMapper.toEntity(userRequestDto);

        userList.add(user);

        return "User create successfully";
    }

    public List<UserResponseDto> getAllUsers() {
        List<UserResponseDto> userResponseDtoList = new ArrayList<>();
        userList.forEach(user -> {
            userResponseDtoList.add(UserMapper.toDto(user));
        });

        return userResponseDtoList;
    }
}
