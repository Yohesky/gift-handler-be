package com.gifts.handler.infrastructure;

import com.gifts.handler.domain.entities.Gift;
import com.gifts.handler.domain.entities.User;
import com.gifts.handler.domain.repositories.GiftRepository;
import com.gifts.handler.domain.repositories.UserRepository;
import com.gifts.handler.infrastructure.adapter.GiftAdapter;
import com.gifts.handler.infrastructure.mapper.GiftMapper;
import com.gifts.handler.infrastructure.mapper.UserMapper;
import com.gifts.handler.infrastructure.persistence.JpaGiftRepository;
import com.gifts.handler.infrastructure.persistence.JpaUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class PostgresAdapter implements GiftRepository, UserRepository {

    @Autowired
    private JpaGiftRepository jpaGiftRepository;

    @Autowired
    private JpaUserRepository jpaUserRepository;

    @Autowired
    private GiftAdapter giftAdapter;

    @Override
    public List<Gift> getGiftsByUser(UUID userDeviceId) {
        return giftAdapter.adapterGifts(jpaGiftRepository.findByUser_UserDeviceId(userDeviceId));
    }

    @Override
    public List<Gift> getAll() {
        return giftAdapter.adapterGifts(this.jpaGiftRepository.findAll());
    }

    @Override
    public Gift saveGift(Gift gift) {
        GiftMapper giftMapper = new GiftMapper();
        UserMapper userMapper = jpaUserRepository.findByUserDeviceId(gift.getUserDeviceId())
                .orElseThrow(() -> new RuntimeException("User not found: " + gift.getUserDeviceId()));
        giftMapper.setUser(userMapper);
        giftMapper.setTitle(gift.getTitle());
        GiftMapper saved = this.jpaGiftRepository.save(giftMapper);
        return giftAdapter.adapterGift(saved);
    }

    @Override
    public Optional<Gift> findById(Integer id) {
        return jpaGiftRepository.findById(id).map(giftAdapter::adapterGift);
    }

    @Override
    public Gift updateGift(Integer id, String title, UUID userDeviceId) {
        GiftMapper giftMapper = jpaGiftRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Gift not found"));

        if (!giftMapper.getUser().getUserDeviceId().equals(userDeviceId)) {
            throw new RuntimeException("No puedes editar un regalo que no creaste");
        }

        giftMapper.setTitle(title);
        GiftMapper updated = jpaGiftRepository.save(giftMapper);
        return giftAdapter.adapterGift(updated);
    }

    @Override
    public List<Gift> deleteGift(Integer id, UUID userDeviceId) {
        GiftMapper giftMapper = jpaGiftRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Gift not found"));

        if (!giftMapper.getUser().getUserDeviceId().equals(userDeviceId)) {
            throw new RuntimeException("No puedes eliminar un regalo que no creaste");
        }

        jpaGiftRepository.delete(giftMapper);
        return getAll();
    }

    @Override
    public Optional<User> findByUserDeviceId(UUID userDeviceId) {
        return jpaUserRepository.findByUserDeviceId(userDeviceId).map(mapper -> {
            User user = new User();
            user.setId(mapper.getId());
            user.setUserDeviceId(mapper.getUserDeviceId());
            return user;
        });
    }

    @Override
    public User save(User user) {
        UserMapper mapper = new UserMapper();
        mapper.setUserDeviceId(user.getUserDeviceId());
        UserMapper saved = jpaUserRepository.save(mapper);
        user.setId(saved.getId());
        return user;
    }
}
