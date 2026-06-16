package com.gifts.handler.infrastructure.persistence;

import com.gifts.handler.infrastructure.mapper.GiftMapper;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface JpaGiftRepository extends JpaRepository<GiftMapper, Integer> {
    List<GiftMapper> findByUser_UserDeviceId(UUID userDeviceId);

}