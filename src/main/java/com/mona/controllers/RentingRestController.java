package com.mona.controllers;

import com.mona.models.Renting;
import com.mona.services.RentingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rentings")
public class RentingRestController {

    @Autowired
    private RentingService rentingService;

    @GetMapping
    @PreAuthorize("hasRole('ROLE_STAFF','ROLE_ADMIN')")
    public ResponseEntity<List<Renting>> getAllRentings() {
        List<Renting> rentings = rentingService.getAllRentings();
        return new ResponseEntity<>(rentings, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_STAFF','ROLE_ADMIN')")
    public ResponseEntity<Renting> getRentingById(@PathVariable("id") Long id) {
        Renting renting = rentingService.getRentingById(id);
        if (renting != null) {
            return new ResponseEntity<>(renting, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    @PreAuthorize("hasRole('ROLE_STAFF','ROLE_ADMIN')")
    public ResponseEntity<String> addRenting(@RequestBody Renting renting) {
        boolean success = rentingService.addRenting(renting);
        if (success) {
            return new ResponseEntity<>("Renting added successfully", HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>("Failed to add renting", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_STAFF','ROLE_ADMIN')")
    public ResponseEntity<String> updateRenting(@PathVariable("id") Long id, @RequestBody Renting updatedRenting) {
        boolean success = rentingService.updateRenting(id, updatedRenting);
        if (success) {
            return new ResponseEntity<>("Renting updated successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Failed to update renting", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_STAFF','ROLE_ADMIN')")
    public ResponseEntity<String> deleteRenting(@PathVariable("id") Long id) {
        boolean success = rentingService.deleteRenting(id);
        if (success) {
            return new ResponseEntity<>("Renting deleted successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Failed to delete renting", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}

