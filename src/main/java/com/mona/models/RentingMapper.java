package com.mona.models;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

public class RentingMapper implements RowMapper<Renting> {

	 @Override
	    public Renting mapRow(ResultSet rs, int rowNum) throws SQLException {
		    Room room = new RoomMapper().mapRow(rs, rowNum);
	        Customer customer = new CustomerMapper().mapRow(rs, rowNum);
	        Employee checkInEmployee = new EmployeeMapper().mapRow(rs, rowNum);
	        
	        Renting renting = new Renting(rs.getLong("renting_id"),room,customer,
	        		rs.getDate("start_date"),rs.getDate("end_date"),checkInEmployee);
	       
	        
	        return renting;
	    }
}
