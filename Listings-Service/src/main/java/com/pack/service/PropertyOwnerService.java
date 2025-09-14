package com.pack.service;

import com.pack.entity.PropertyOwner;

import java.util.List;
import java.util.Optional;

public interface PropertyOwnerService {
    PropertyOwner createOwner(PropertyOwner owner);
    PropertyOwner updateOwner(Long id, PropertyOwner owner);
    void deleteOwner(Long id);
    Optional<PropertyOwner> getOwnerById(Long id);
    List<PropertyOwner> getAllOwners();

    PropertyOwner approveOwner(Long id);
    PropertyOwner verifyOwner(Long id);
    PropertyOwner lockOwner(Long id);
    PropertyOwner unlockOwner(Long id);
}
