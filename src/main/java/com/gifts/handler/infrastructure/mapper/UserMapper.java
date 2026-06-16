package com.gifts.handler.infrastructure.mapper;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "users")
@Getter
@Setter
public class UserMapper {

    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private Integer id;

    @Column(name="user_device_id", nullable = false)
    private UUID userDeviceId;


    //this user in mappedBy has nothing to do with sql structure table
    //It's because the name that has the relation in GiftMapper
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<GiftMapper> gifts;
}
