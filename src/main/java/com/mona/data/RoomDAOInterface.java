package com.mona.data;

import java.util.List;
import com.mona.models.Room;

public interface RoomDAOInterface {
	



	    // Method to add a new room to the database
	    boolean addRoom(Room room);

	    // Method to update an existing room in the database
	    boolean updateRoom(Room room);

	    // Method to delete a room from the database by its ID
	    boolean deleteRoom(long roomId);

	    // Method to retrieve a room from the database by its ID
	    Room getRoomById(long roomId);

	    // Method to retrieve all rooms from the database
	    List<Room> getAllRooms();

	    // Method to search for rooms based on a search term
	    List<Room> searchRooms(String searchTerm);

	    // Add any additional methods as needed



}
