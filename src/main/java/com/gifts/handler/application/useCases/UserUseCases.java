package com.gifts.handler.application.useCases;

import com.gifts.handler.domain.entities.User;
import com.gifts.handler.domain.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class UserUseCases {

    @Autowired
    private UserRepository userRepository;

    public User registerUser(UUID userDeviceId) {
        Optional<User> existing = userRepository.findByUserDeviceId(userDeviceId);
        if (existing.isPresent()) {
            return existing.get();
        }
        User user = new User();
        user.setUserDeviceId(userDeviceId);
        return userRepository.save(user);
    }
}
