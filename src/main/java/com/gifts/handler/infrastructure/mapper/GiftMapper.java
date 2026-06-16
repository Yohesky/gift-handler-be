package com.gifts.handler.infrastructure.mapper;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "gifts")
@Setter
@Getter
public class GiftMapper {

    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "title", nullable = false, length = 250)
    private String title;

    //who belongs this gift
    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "user_device_id", nullable = false)
    private UserMapper user;

}
