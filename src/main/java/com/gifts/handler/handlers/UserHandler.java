package com.gifts.handler.handlers;

import com.gifts.handler.application.useCases.UserUseCases;
import com.gifts.handler.domain.entities.User;
import com.gifts.handler.domain.shared.EntityResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RequestMapping("/api/v1/user")
@RestController
public class UserHandler {

    @Autowired
    private UserUseCases userUseCases;

    @PostMapping
    ResponseEntity<EntityResponse<User>> registerUser(@RequestBody User user) {
        try {
            User registered = userUseCases.registerUser(user.getUserDeviceId());
            return ResponseEntity.ok(EntityResponse.success(registered));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(EntityResponse.error("BAD_REQUEST", e.getMessage()));
        }
    }
}
