package com.communityzone.managment_zone.service;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.communityzone.managment_zone.model.Booking;
import com.communityzone.managment_zone.repository.BookingRepository;

@Service
public class BookingService {
    @Autowired
    BookingRepository repository;

    // public boolean saveData(Booking data){}
    // public boolean settUserDb(Booking data, UUID id){}
    // public boolean dropUser(UUID id){}
    // public boolean getUserDb(){}
}
