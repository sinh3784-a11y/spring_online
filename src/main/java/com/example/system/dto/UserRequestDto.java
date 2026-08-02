package com.example.system.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserRequestDto {
    
    private String username;
    private String email;
    private String password;
}
