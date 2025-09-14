package com.pack.service.impl;

import com.pack.entity.PropertyOwner;
import com.pack.repository.PropertyOwnerRepository;
import com.pack.service.PropertyOwnerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PropertyOwnerServiceImpl implements PropertyOwnerService {

    private final PropertyOwnerRepository repository;

    @Override
    public PropertyOwner createOwner(PropertyOwner owner) {
        return repository.save(owner);
    }

    @Override
    public PropertyOwner updateOwner(Long id, PropertyOwner owner) {
        PropertyOwner existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Owner not found"));
        existing.setName(owner.getName());
        existing.setImage(owner.getImage());
        existing.setLat(owner.getLat());
        existing.setLng(owner.getLng());
        existing.setAddress(owner.getAddress());
        existing.setLastLogin(owner.getLastLogin());
        existing.setVerified(owner.isVerified());
        existing.setLocked(owner.isLocked());
        existing.setApproved(owner.isApproved());
        return repository.save(existing);
    }

    @Override
    public void deleteOwner(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Optional<PropertyOwner> getOwnerById(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<PropertyOwner> getAllOwners() {
        return repository.findAll();
    }

    @Override
    public PropertyOwner approveOwner(Long id) {
        PropertyOwner owner = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Owner not found"));
        owner.setApproved(true);
        return repository.save(owner);
    }

    @Override
    public PropertyOwner verifyOwner(Long id) {
        PropertyOwner owner = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Owner not found"));
        owner.setVerified(true);
        return repository.save(owner);
    }

    @Override
    public PropertyOwner lockOwner(Long id) {
        PropertyOwner owner = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Owner not found"));
        owner.setLocked(true);
        return repository.save(owner);
    }

    @Override
    public PropertyOwner unlockOwner(Long id) {
        PropertyOwner owner = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Owner not found"));
        owner.setLocked(false);
        return repository.save(owner);
    }
}

