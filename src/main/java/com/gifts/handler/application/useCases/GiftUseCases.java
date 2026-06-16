package com.gifts.handler.application.useCases;

import com.gifts.handler.domain.entities.Gift;
import com.gifts.handler.domain.repositories.GiftRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class GiftUseCases {

    @Autowired
    private GiftRepository giftRepository;

    public List<Gift> getGiftByUserDeviceId(UUID userDeviceId) {
        return this.giftRepository.getGiftsByUser(userDeviceId);
    }

    public List<Gift> getAllGifts() {
        return this.giftRepository.getAll();
    }

    public Gift saveGift(Gift gift) {
        return this.giftRepository.saveGift(gift);
    }

    public Gift updateGift(Integer id, String title, UUID userDeviceId) {
        return this.giftRepository.updateGift(id, title, userDeviceId);
    }

    public List<Gift> deleteGift(Integer id, UUID userDeviceId) {
        return this.giftRepository.deleteGift(id, userDeviceId);
    }
}
