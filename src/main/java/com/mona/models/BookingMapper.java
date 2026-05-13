package com.mona.models;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

public class BookingMapper implements RowMapper<Booking> {

	 @Override
	    public Booking mapRow(ResultSet rs, int rowNum) throws SQLException {
		 Booking booking = new Booking();
	        booking.setBookingId(rs.getLong("booking_id"));
	        
	        // Assuming you have RoomMapper and CustomerMapper classes to map room and customer entities
	        Room room = new RoomMapper().mapRow(rs, rowNum);
	        booking.setRoom(room);
	        
	        Customer customer = new CustomerMapper().mapRow(rs, rowNum);
	        booking.setCustomer(customer);
	        
	        booking.setStartDate(rs.getDate("start_date"));
	        booking.setEndDate(rs.getDate("end_date"));
	        booking.setArchived(rs.getBoolean("is_archived"));
	        
	        return booking;
	        
	    }

}
