package com.gifts.handler.domain.repositories;

import com.gifts.handler.domain.entities.Gift;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface GiftRepository {
    List<Gift> getGiftsByUser(UUID userDeviceId);

    List<Gift> getAll();

    Gift saveGift(Gift gift);

    Optional<Gift> findById(Integer id);

    Gift updateGift(Integer id, String title, UUID userDeviceId);

    List<Gift> deleteGift(Integer id, UUID userDeviceId);
}
