package com.gifts.handler.infrastructure.adapter;

import com.gifts.handler.domain.entities.Gift;
import com.gifts.handler.infrastructure.mapper.GiftMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GiftAdapter {

    public List<Gift> adapterGifts(List<GiftMapper> gifts) {
        return gifts.stream().map(this::adapterGift).toList();
    }

    public Gift adapterGift(GiftMapper currentGift) {
        Gift giftToDomain = new Gift();
        giftToDomain.setId(currentGift.getId());
        giftToDomain.setTitle(currentGift.getTitle());
        giftToDomain.setUserDeviceId(currentGift.getUser().getUserDeviceId());
        return giftToDomain;
    }
}
