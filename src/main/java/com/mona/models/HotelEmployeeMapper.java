package com.mona.models;

import java.sql.ResultSet;
import java.sql.SQLException;
import org.springframework.jdbc.core.RowMapper;
import com.mona.models.HotelEmployee;

public class HotelEmployeeMapper implements RowMapper<HotelEmployee> {

    @Override
    public HotelEmployee mapRow(ResultSet rs, int rowNum) throws SQLException {
        HotelEmployee hotelEmployee = new HotelEmployee();
        hotelEmployee.setId(rs.getLong("id"));
        
        // Assuming you have HotelMapper, EmployeeMapper, and RoleMapper classes to map hotel, employee, and role entities respectively
        Hotel hotel = new HotelMapper().mapRow(rs, rowNum);
        Employee employee = new EmployeeMapper().mapRow(rs, rowNum);
        Role role = new RoleMapper().mapRow(rs, rowNum);
        
        hotelEmployee.setHotel(hotel);
        hotelEmployee.setEmployee(employee);
        hotelEmployee.setRole(role);
        
        return hotelEmployee;
    }
}
