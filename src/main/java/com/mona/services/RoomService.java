package com.mona.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.mona.data.RoomDAOInterface;
import com.mona.models.Room;

@Service
public class RoomService implements RoomServiceInterface {

    @Autowired
    private RoomDAOInterface roomDAO;

    @Override
    public List<Room> getAllRooms() {
        return roomDAO.getAllRooms();
    }

    @Override
    public Room getRoomById(long roomId) {
        return roomDAO.getRoomById(roomId);
    }

    @Override
    public List<Room> searchRooms(String searchTerm) {
        return roomDAO.searchRooms(searchTerm);
    }

    @Override
    public boolean addRoom(Room room) {
        return roomDAO.addRoom(room);
    }

    @Override
    public boolean updateRoom(Room room) {
        return roomDAO.updateRoom(room);
    }

    @Override
    public boolean deleteRoom(long roomId) {
        return roomDAO.deleteRoom(roomId);
    }
}
