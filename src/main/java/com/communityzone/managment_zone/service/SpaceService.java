package com.communityzone.managment_zone.service;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.communityzone.managment_zone.model.Space;
import com.communityzone.managment_zone.repository.SpaceRepository;

@Service
public class SpaceService {
    @Autowired
    SpaceRepository repository;

    // public boolean saveData(Space data){}
    // public boolean settUserDb(Space data, UUID id){}
    // public boolean dropUser(UUID id){}
    // public boolean getUserDb(){}
}
