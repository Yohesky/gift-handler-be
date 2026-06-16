package com.gifts.handler.domain.entities;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Setter
@Getter
public class User {
    private Integer id;
    private UUID userDeviceId;
}
