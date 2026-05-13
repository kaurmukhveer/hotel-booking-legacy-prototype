package com.mona.models;

import java.sql.ResultSet;
import java.sql.SQLException;
import org.springframework.jdbc.core.RowMapper;

public class RoomMapper implements RowMapper<Room> {

    @Override
    public Room mapRow(ResultSet rs, int rowNum) throws SQLException {
    	Hotel hotel = new HotelMapper().mapRow(rs, rowNum);
        
        Room room = new Room(rs.getLong("roomId"),hotel,rs.getDouble("price"),rs.getString("amenities"),
        		rs.getString("capacity"),rs.getBoolean("seaView"),rs.getBoolean("mountainView"),rs.getBoolean("extendable"),rs.getString("problems"));
       
        // Assuming "hotel_id" is an integer in the database
      
        return room;
    }
    
 
}
