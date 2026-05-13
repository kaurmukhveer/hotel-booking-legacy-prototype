package com.mona.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.mona.models.HotelChain;
import com.mona.services.HotelChainServiceInterface;

@RestController
@RequestMapping("/api/hotel-chains")
public class HotelChainRestController {

    @Autowired
    private HotelChainServiceInterface hotelChainService;

    @GetMapping
    public ResponseEntity<List<HotelChain>> getAllHotelChains() {
        List<HotelChain> hotelChains = hotelChainService.getAllHotelChains();
        return new ResponseEntity<>(hotelChains, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_STAFF','ROLE_ADMIN')")
    public ResponseEntity<HotelChain> getHotelChainById(@PathVariable("id") int id) {
        HotelChain hotelChain = hotelChainService.getHotelChainById(id);
        if (hotelChain != null) {
            return new ResponseEntity<>(hotelChain, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<String> addHotelChain(@RequestBody HotelChain hotelChain) {
        boolean success = hotelChainService.addHotelChain(hotelChain);
        if (success) {
            return new ResponseEntity<>("Hotel chain added successfully", HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>("Failed to add hotel chain", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<String> updateHotelChain(@PathVariable("id") int id, @RequestBody HotelChain updatedHotelChain) {
        boolean success = hotelChainService.updateHotelChain(id, updatedHotelChain);
        if (success) {
            return new ResponseEntity<>("Hotel chain updated successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Failed to update hotel chain", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<String> deleteHotelChain(@PathVariable("id") int id) {
        boolean success = hotelChainService.deleteHotelChain(id);
        if (success) {
            return new ResponseEntity<>("Hotel chain deleted successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Failed to delete hotel chain", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
