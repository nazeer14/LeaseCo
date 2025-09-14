package com.pack.controller;

import com.pack.entity.PropertyOwner;
import com.pack.service.PropertyOwnerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/property-owners")
@RequiredArgsConstructor
public class PropertyOwnerController {

    private final PropertyOwnerService service;

    @PostMapping
    public ResponseEntity<PropertyOwner> createOwner(@RequestBody PropertyOwner owner) {
        return ResponseEntity.ok(service.createOwner(owner));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PropertyOwner> updateOwner(
            @PathVariable Long id,
            @RequestBody PropertyOwner owner) {
        return ResponseEntity.ok(service.updateOwner(id, owner));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOwner(@PathVariable Long id) {
        service.deleteOwner(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PropertyOwner> getOwner(@PathVariable Long id) {
        return service.getOwnerById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<PropertyOwner>> getAllOwners() {
        return ResponseEntity.ok(service.getAllOwners());
    }

    // Extra endpoints for admin actions
    @PatchMapping("/{id}/approve")
    public ResponseEntity<PropertyOwner> approveOwner(@PathVariable Long id) {
        return ResponseEntity.ok(service.approveOwner(id));
    }

    @PatchMapping("/{id}/verify")
    public ResponseEntity<PropertyOwner> verifyOwner(@PathVariable Long id) {
        return ResponseEntity.ok(service.verifyOwner(id));
    }

    @PatchMapping("/{id}/lock")
    public ResponseEntity<PropertyOwner> lockOwner(@PathVariable Long id) {
        return ResponseEntity.ok(service.lockOwner(id));
    }

    @PatchMapping("/{id}/unlock")
    public ResponseEntity<PropertyOwner> unlockOwner(@PathVariable Long id) {
        return ResponseEntity.ok(service.unlockOwner(id));
    }
}
