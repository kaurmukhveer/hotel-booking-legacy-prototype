package com.mona.data;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.mona.models.Room;
import com.mona.models.RoomMapper;



	@Repository
	public class RoomDAO implements RoomDAOInterface {

	    @Autowired
	    private JdbcTemplate jdbcTemplate;

	    @Override
	    public boolean addRoom(Room room) {
	        String sql = "INSERT INTO rooms (hotel_id, price, amenities, capacity, seaView, mountainView, extendable, problems) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
	        int rowsAffected = jdbcTemplate.update(sql, room.getHotel(), room.getPrice(), room.getAmenities(), room.getCapacity(), room.isSeaView(), room.isMountainView(), room.isExtendable(), room.getProblems());
	        return rowsAffected > 0;
	    }

	    @Override
	    public boolean updateRoom(Room room) {
	        String sql = "UPDATE rooms SET hotel_id=?, price=?, amenities=?, capacity=?, seaView=?, mountainView=?, extendable=?, problems=? WHERE room_id=?";
	        int rowsAffected = jdbcTemplate.update(sql, room.getHotel(), room.getPrice(), room.getAmenities(), room.getCapacity(), room.isSeaView(), room.isMountainView(), room.isExtendable(), room.getProblems(), room.getRoomId());
	        return rowsAffected > 0;
	    }

	    @Override
	    public boolean deleteRoom(long roomId) {
	        String sql = "DELETE FROM rooms WHERE room_id=?";
	        int rowsAffected = jdbcTemplate.update(sql, roomId);
	        return rowsAffected > 0;
	    }

	    @Override
	    public Room getRoomById(long roomId) {
	        String sql = "SELECT * FROM rooms WHERE room_id=?";
	        return jdbcTemplate.queryForObject(sql, new RoomMapper(), roomId);
	    }

	    @Override
	    public List<Room> getAllRooms() {
	        String sql = "SELECT * FROM rooms";
	        return jdbcTemplate.query(sql, new RoomMapper());
	    }

	    @Override
	    public List<Room> searchRooms(String searchTerm) {
	        String sql = "SELECT * FROM rooms WHERE amenities LIKE ?";
	        return jdbcTemplate.query(sql, new RoomMapper(), "%" + searchTerm + "%");
	    }

}
