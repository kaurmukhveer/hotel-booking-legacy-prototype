package com.mona.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.mona.models.Role;
import com.mona.services.RoleServiceInterface;

@RestController
@RequestMapping("/api/roles")
public class RoleRestController {

    @Autowired
    private RoleServiceInterface roleService;

    @GetMapping
    @PreAuthorize("hasRole('ROLE_STAFF','ROLE_ADMIN')")
    public ResponseEntity<List<Role>> getAllRoles() {
        List<Role> roles = roleService.getAllRoles();
        return new ResponseEntity<>(roles, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_STAFF','ROLE_ADMIN')")
    public ResponseEntity<Role> getRoleById(@PathVariable("id") int id) {
        Role role = roleService.getRoleById(id);
        if (role != null) {
            return new ResponseEntity<>(role, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<String> addRole(@RequestBody Role role) {
        boolean success = roleService.addRole(role);
        if (success) {
            return new ResponseEntity<>("Role added successfully", HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>("Failed to add role", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<String> updateRole(@PathVariable("id") int id, @RequestBody Role updatedRole) {
        boolean success = roleService.updateRole(id, updatedRole);
        if (success) {
            return new ResponseEntity<>("Role updated successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Failed to update role", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<String> deleteRole(@PathVariable("id") int id) {
        boolean success = roleService.deleteRole(id);
        if (success) {
            return new ResponseEntity<>("Role deleted successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Failed to delete role", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
