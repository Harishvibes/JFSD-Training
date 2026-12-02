package com.training.Threshold_Management.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.training.Threshold_Management.common.exception.EmailDuplicateException;
import com.training.Threshold_Management.dto.RegisterRequest;

class UserServiceTest {

    private final UserService userService = new UserService(new BCryptPasswordEncoder());

    @Test
    void registerNormalizesEmailAndReturnsCreatedUser() {
        RegisterRequest request = createUser("  Person@Example.com ");

        var response = userService.register(request);

        assertEquals(1, response.id());
        assertEquals("Person", response.firstName());
        assertEquals("Example", response.lastName());
        assertEquals("person@example.com", response.email());
        assertEquals("1234567890", response.mobileNumber());
    }

    @Test
    void registerRejectsDuplicateEmailRegardlessOfCase() {
        userService.register(createUser("person@example.com"));

        assertThrows(EmailDuplicateException.class,
            () -> userService.register(createUser("PERSON@EXAMPLE.COM")));
    }

    private RegisterRequest createUser(String email) {
        RegisterRequest user = new RegisterRequest();
        user.setFirstName("Person");
        user.setLastName("Example");
        user.setEmail(email);
        user.setPassword("StrongPass1!");
        user.setMobileNumber("1234567890");
        return user;
    }
}
