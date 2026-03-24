package com.communityzone.managment_zone.service;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.communityzone.managment_zone.model.User;
import com.communityzone.managment_zone.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public User saveUser(User data) {
        return repository.save(data);
    }

    public boolean saveData(User data) {
        // if (data.getNomber() == null) {
        //     throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Don't fount");
        // }
        return false;
    }

    public boolean settUserDb(User data, UUID id) {
        // valudar que datos me envian si estos cumplen relgas de negocio y modificar
        // los datos en db con el repo

        return false;
    }

    public boolean dropUser(UUID id) {
        //Buscar y valudar si el ID que me envia existe
        //aliminar e registro en db 
        return false;
    }

    public boolean getUserDb() {
        //Dependiendo del parametro de busqyeda debo implementar validaciones
        //devuelve los usuario o susario que necesito en db
        return false;
    }
}
