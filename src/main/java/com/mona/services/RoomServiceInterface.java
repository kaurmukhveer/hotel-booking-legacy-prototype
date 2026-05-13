package com.mona.services;

import java.util.List;
import com.mona.models.Room;

public interface RoomServiceInterface {

    // Method to retrieve all rooms
    List<Room> getAllRooms();

    // Method to retrieve a room by its ID
    Room getRoomById(long roomId);

    // Method to search for rooms based on a search term
    List<Room> searchRooms(String searchTerm);

    // Method to add a new room
    boolean addRoom(Room room);

    // Method to update an existing room
    boolean updateRoom(Room room);

    // Method to delete a room
    boolean deleteRoom(long roomId);
}

