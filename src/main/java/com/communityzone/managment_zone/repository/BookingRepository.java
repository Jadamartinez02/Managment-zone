package com.communityzone.managment_zone.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.communityzone.managment_zone.model.Booking;

@Repository
public interface BookingRepository extends JpaRepository<Booking, UUID> {

}
    