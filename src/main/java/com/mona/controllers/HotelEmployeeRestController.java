package com.mona.controllers;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.mona.models.HotelEmployee;
import com.mona.services.HotelEmployeeServiceInterface;

@RestController
@RequestMapping("/api/hotelEmployees")
public class HotelEmployeeRestController {

    @Autowired
    private HotelEmployeeServiceInterface hotelEmployeeService;

    @GetMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<List<HotelEmployee>> getAllHotelEmployees() {
        List<HotelEmployee> hotelEmployees = hotelEmployeeService.getAllHotelEmployees();
        return new ResponseEntity<>(hotelEmployees, HttpStatus.OK);
    }

    @PostMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<String> addHotelEmployee(@RequestBody HotelEmployee hotelEmployee) {
        boolean success = hotelEmployeeService.addHotelEmployee(hotelEmployee);
        if (success) {
            return new ResponseEntity<>("Hotel employee added successfully", HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>("Failed to add hotel employee", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/{hotelId}/{employeeId}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<String> updateHotelEmployee(@PathVariable("hotelId") int hotelId, @PathVariable("employeeId") int employeeId, @RequestBody HotelEmployee updatedHotelEmployee) {
        boolean success = hotelEmployeeService.updateHotelEmployee(hotelId, employeeId, updatedHotelEmployee);
        if (success) {
            return new ResponseEntity<>("Hotel employee updated successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Failed to update hotel employee", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{hotelId}/{employeeId}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<String> deleteHotelEmployee(@PathVariable("hotelId") int hotelId, @PathVariable("employeeId") int employeeId) {
        boolean success = hotelEmployeeService.deleteHotelEmployee(hotelId, employeeId);
        if (success) {
            return new ResponseEntity<>("Hotel employee deleted successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Failed to delete hotel employee", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}

