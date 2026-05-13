package com.mona.data;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import com.mona.models.Hotel;
import com.mona.models.HotelMapper;

@Repository
public class HotelDAO implements HotelDAOInterface {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public boolean addHotel(Hotel hotel) {
        String sql = "INSERT INTO hotels (chain_id, name, category, address, contact_email, contact_phone, total_rooms) VALUES (?, ?, ?, ?, ?, ?, ?)";
        int rowsAffected = jdbcTemplate.update(sql, hotel.getChain(), hotel.getName(), hotel.getCategory(), hotel.getAddress(), hotel.getContactEmail(), hotel.getContactPhone(), hotel.getTotalRooms());
        return rowsAffected > 0;
    }

    @Override
    public boolean updateHotel(int id ,Hotel hotel) {
        String sql = "UPDATE hotels SET chain_id=?, name=?, category=?, address=?, contact_email=?, contact_phone=?, total_rooms=? WHERE hotel_id=?";
        int rowsAffected = jdbcTemplate.update(sql, hotel.getChain(), hotel.getName(), hotel.getCategory(), hotel.getAddress(), hotel.getContactEmail(), hotel.getContactPhone(), hotel.getTotalRooms(), id);
        return rowsAffected > 0;
    }

    @Override
    public boolean deleteHotel(int hotelId) {
        String sql = "DELETE FROM hotels WHERE hotel_id=?";
        int rowsAffected = jdbcTemplate.update(sql, hotelId);
        return rowsAffected > 0;
    }

    @Override
    public Hotel getHotelById(int hotelId) {
        String sql = "SELECT * FROM hotels WHERE hotel_id=?";
        return jdbcTemplate.queryForObject(sql, new HotelMapper(), hotelId);
    }

    @Override
    public List<Hotel> getAllHotels() {
        String sql = "SELECT * FROM hotels";
        return jdbcTemplate.query(sql, new HotelMapper());
    }

    @Override
    public List<Hotel> searchHotels(String searchTerm) {
        String sql = "SELECT * FROM hotels WHERE name LIKE ?";
        return jdbcTemplate.query(sql, new HotelMapper(), "%" + searchTerm + "%");
    }

	
}


