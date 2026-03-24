package com.communityzone.managment_zone.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.communityzone.managment_zone.model.Space;

@Repository
public interface SpaceRepository extends JpaRepository<Space, UUID> {

}
