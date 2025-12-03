package com.example.dungeon.service;

import com.example.dungeon.dto.RegistrationRequest;
import com.example.dungeon.entity.Hero;
import com.example.dungeon.entity.Role;
import com.example.dungeon.entity.User;
import com.example.dungeon.repository.RoleRepository;
import com.example.dungeon.repository.UserRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@SpringBootTest
@Transactional
public class UserServiceTest {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @BeforeEach
    void setUp() {
        if (roleRepository.findByName("ROLE_USER") == null) {
            Role role = new Role();
            role.setName("ROLE_USER");
            roleRepository.save(role);
        }
    }

    @Test
    void registerNewUserTest() {
        RegistrationRequest request = new RegistrationRequest();
        request.setEmail("testuser@example.com");
        request.setUsername("TestUser");
        request.setPassword("123456");
        request.setHeroName("TestHero");

        userService.registerNewUser(request);

        User savedUser = userRepository.findByEmail("testuser@example.com")
                .orElseThrow(() -> new NoSuchElementException("User not found"));

        Assertions.assertEquals("testuser@example.com", savedUser.getEmail());
        Assertions.assertTrue(passwordEncoder.matches("123456", savedUser.getPassword()));
        Assertions.assertNotNull(savedUser.getHero());
        Assertions.assertEquals("TestHero", savedUser.getHero().getName());
        Assertions.assertFalse(savedUser.getRoles().isEmpty());
        Assertions.assertEquals("ROLE_USER", savedUser.getRoles().get(0).getName());
    }

    @Test
    void loadUserByUsernameTest() {
        RegistrationRequest request = new RegistrationRequest();
        request.setEmail("loginuser@example.com");
        request.setUsername("LoginUser");
        request.setPassword("password");
        request.setHeroName("LoginHero");

        userService.registerNewUser(request);

        User userDetails = (User) userService.loadUserByUsername("loginuser@example.com");

        Assertions.assertEquals("loginuser@example.com", userDetails.getEmail());
        Assertions.assertEquals("LoginHero", userDetails.getHero().getName());
        Assertions.assertFalse(userDetails.getRoles().isEmpty());
    }

    @Test
    void duplicateEmailRegistrationTest() {
        RegistrationRequest request = new RegistrationRequest();
        request.setEmail("duplicate@example.com");
        request.setUsername("DupUser");
        request.setPassword("pass");
        request.setHeroName("DupHero");

        userService.registerNewUser(request);

        RegistrationRequest duplicateRequest = new RegistrationRequest();
        duplicateRequest.setEmail("duplicate@example.com");
        duplicateRequest.setUsername("AnotherUser");
        duplicateRequest.setPassword("pass2");
        duplicateRequest.setHeroName("AnotherHero");

        Assertions.assertThrows(IllegalStateException.class, () -> userService.registerNewUser(duplicateRequest));
    }
}
