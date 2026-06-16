package com.gifts.handler.infrastructure.persistence;

import com.gifts.handler.infrastructure.mapper.UserMapper;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface JpaUserRepository extends JpaRepository<UserMapper, Integer> {
    public Optional<UserMapper> findByUserDeviceId(UUID userDeviceId);
}
