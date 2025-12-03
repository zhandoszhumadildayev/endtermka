package com.example.dungeon.controller;

import com.example.dungeon.dto.RegistrationRequest;
import com.example.dungeon.service.MonsterService;
import com.example.dungeon.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;
    private final MonsterService monsterService;

    @GetMapping
    public String checkHealth() {
        return "Dungeon Auth is working";
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegistrationRequest request) {
        userService.registerNewUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body("User registered and Hero created");
    }

    @GetMapping("/login")
    public ResponseEntity<String> login() {
        return ResponseEntity.ok("Login successful");
    }

    @GetMapping("/secret-test")
    public ResponseEntity<String> secretTest() {
        return ResponseEntity.ok("You are logged in!");
    }

    @GetMapping("/monsters")
    @PreAuthorize("hasAuthority('ROLE_USER')")
    public ResponseEntity<?> getAllMonsters() {
        return new ResponseEntity<>(monsterService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/admin/panel")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<String> getAdminPanel() {
        return ResponseEntity.ok("Welcome to the Admin Panel!");
    }
}
