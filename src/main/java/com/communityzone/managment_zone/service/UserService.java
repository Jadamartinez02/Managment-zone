package com.communityzone.managment_zone.service;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.communityzone.managment_zone.model.User;
import com.communityzone.managment_zone.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }
    
    public User saveUser(User data){
        return repository.save(data);
    }

    // public boolean saveData(User data){}
    // public boolean settUserDb(User data, UUID id){}
    // public boolean dropUser(UUID id){}
    // public boolean getUserDb(){}
}
