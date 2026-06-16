package com.gifts.handler.handlers;

import com.gifts.handler.application.useCases.GiftUseCases;
import com.gifts.handler.domain.entities.Gift;
import com.gifts.handler.domain.shared.EntityResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RequestMapping("/api/v1/gift")
@RestController
public class GiftHandler {

    @Autowired
    private GiftUseCases giftUseCases;

    @GetMapping("/list")
    ResponseEntity<EntityResponse<List<Gift>>> getList() {
        List<Gift> gifts = this.giftUseCases.getAllGifts();
        return ResponseEntity.ok(EntityResponse.success(gifts));
    }

    @PostMapping
    ResponseEntity<EntityResponse<Gift>> saveGift(@RequestBody Gift gift) {
        try {
            Gift saved = this.giftUseCases.saveGift(gift);
            return ResponseEntity.status(HttpStatus.CREATED).body(EntityResponse.success(saved));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(EntityResponse.error("BAD_REQUEST", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    ResponseEntity<EntityResponse<Gift>> updateGift(@PathVariable Integer id, @RequestBody Gift gift) {
        try {
            Gift updated = this.giftUseCases.updateGift(id, gift.getTitle(), gift.getUserDeviceId());
            return ResponseEntity.ok(EntityResponse.success(updated));
        } catch (RuntimeException e) {
            if (e.getMessage().contains("No puedes editar")) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN)
                        .body(EntityResponse.error("FORBIDDEN", e.getMessage()));
            }
            if (e.getMessage().contains("not found")) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(EntityResponse.error("NOT_FOUND", e.getMessage()));
            }
            return ResponseEntity.badRequest().body(EntityResponse.error("BAD_REQUEST", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    ResponseEntity<EntityResponse<List<Gift>>> deleteGift(
            @PathVariable Integer id,
            @RequestParam(value = "user_device_id") UUID userDeviceId) {
        try {
            List<Gift> remaining = this.giftUseCases.deleteGift(id, userDeviceId);
            return ResponseEntity.ok(EntityResponse.success(remaining));
        } catch (RuntimeException e) {
            if (e.getMessage().contains("No puedes eliminar")) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN)
                        .body(EntityResponse.error("FORBIDDEN", e.getMessage()));
            }
            if (e.getMessage().contains("not found")) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(EntityResponse.error("NOT_FOUND", e.getMessage()));
            }
            return ResponseEntity.badRequest().body(EntityResponse.error("BAD_REQUEST", e.getMessage()));
        }
    }
}
