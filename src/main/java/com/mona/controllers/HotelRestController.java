package com.mona.controllers;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.mona.models.Hotel;
import com.mona.services.HotelServiceInterface;

@RestController
@RequestMapping("/api/hotels")
public class HotelRestController {

    @Autowired
    private HotelServiceInterface hotelService;

    @GetMapping
    public ResponseEntity<List<Hotel>> getAllHotels() {
        List<Hotel> hotels = hotelService.getAllHotels();
        return new ResponseEntity<>(hotels, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_STAFF','ROLE_ADMIN')")
    public ResponseEntity<Hotel> getHotelById(@PathVariable("id") int id) {
        Hotel hotel = hotelService.getHotelById(id);
        if (hotel != null) {
            return new ResponseEntity<>(hotel, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<String> addHotel(@RequestBody Hotel hotel) {
        boolean success = hotelService.createHotel(hotel);
        if (success) {
            return new ResponseEntity<>("Hotel added successfully", HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>("Failed to add hotel", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<String> updateHotel(@PathVariable("id") int id, @RequestBody Hotel updatedHotel) {
        boolean success = hotelService.updateHotel( id ,updatedHotel);
        if (success) {
            return new ResponseEntity<>("Hotel updated successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Failed to update hotel", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<String> deleteHotel(@PathVariable("id") int id) {
        boolean success = hotelService.deleteHotel(id);
        if (success) {
            return new ResponseEntity<>("Hotel deleted successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Failed to delete hotel", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}

