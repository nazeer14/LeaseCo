package com.pack.repository;

import com.pack.entity.PropertyOwner;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PropertyOwnerRepository extends JpaRepository<PropertyOwner, Long> {
    Optional<PropertyOwner> findByNumber(String number);
}

