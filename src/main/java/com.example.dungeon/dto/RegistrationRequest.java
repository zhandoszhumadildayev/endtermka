package com.example.dungeon.dto;

import lombok.Data;

@Data
public class RegistrationRequest {
    private String email;
    private String username;
    private String password;
    private String heroName;
}
