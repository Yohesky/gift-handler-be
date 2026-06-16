package com.gifts.handler.domain.repositories;

import com.gifts.handler.domain.entities.User;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository {
    Optional<User> findByUserDeviceId(UUID userDeviceId);

    User save(User user);
}
