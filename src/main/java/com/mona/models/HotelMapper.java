package com.mona.models;

import java.sql.ResultSet;
import java.sql.SQLException;
import org.springframework.jdbc.core.RowMapper;

public class HotelMapper implements RowMapper<Hotel> {

    @Override
    public Hotel mapRow(ResultSet rs, int rowNum) throws SQLException {
    	// Assuming you have a HotelChainMapper class to map hotel chain entities
        HotelChain chain = new HotelChainMapper().mapRow(rs, rowNum);
        
        Hotel hotel = new Hotel(rs.getLong("hotel_id"),chain,rs.getString("name"),rs.getString("category"),rs.getString("address"),rs.getString("contact_email"),
        		rs.getString("contact_phone"),rs.getInt("total_rooms"));

        return hotel;
    }
}
