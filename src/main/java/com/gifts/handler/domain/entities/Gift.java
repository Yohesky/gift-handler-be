package com.gifts.handler.domain.entities;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Setter
@Getter
public class Gift {
    private Integer id;
    private String title;
    private UUID userDeviceId;
}
