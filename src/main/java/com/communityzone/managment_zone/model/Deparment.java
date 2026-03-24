package com.communityzone.managment_zone.model;

import java.util.UUID;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Deparment {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

}
