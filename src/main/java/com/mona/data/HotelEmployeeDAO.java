package com.mona.data;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import com.mona.models.*;

import java.util.List;

import javax.sql.DataSource;

@Repository
public class HotelEmployeeDAO implements HotelEmployeeDAOInterface {
	 @Autowired
	DataSource dataSource;
	 @Autowired
    private HotelDAO hotelDAO;
	private EmployeeDAO employeeDAO;
    private JdbcTemplate jdbcTemplate;

    @Override
    public boolean addHotelEmployee(HotelEmployee hotelEmployee) {
        String sql = "INSERT INTO hotel_employees (hotel_id, employee_id, role_id) VALUES (?, ?, ?)";
        int rowsAffected = jdbcTemplate.update(sql, hotelEmployee.getId(), hotelEmployee.getEmployee(), hotelEmployee.getRole());
        return rowsAffected > 0;
    }

    @Override
    public boolean updateHotelEmployee(int id ,int employeeId,HotelEmployee hotelEmployee) {
        String sql = "UPDATE hotel_employees SET employee_id=?, role_id=? WHERE hotel_id=?";
        int rowsAffected= jdbcTemplate.update(sql, hotelEmployee.getEmployee(), hotelEmployee.getRole(), id);
        return rowsAffected > 0;
    }

    @Override
    public boolean deleteHotelEmployee(int hotelId, int employeeId) {
        String sql = "DELETE FROM hotel_employees WHERE hotel_id=? AND employee_id=?";
        int rowsAffected = jdbcTemplate.update(sql, hotelDAO.getHotelById(hotelId), employeeDAO.getEmployeeById(employeeId));
        return rowsAffected > 0;
    }

    @Override
    public HotelEmployee getHotelEmployeeById(int hotelId, int employeeId) {
        List<HotelEmployee> results = jdbcTemplate.query("SELECT * FROM hotel_employees WHERE hotel_id = ? AND employee_id = ?", new HotelEmployeeMapper(), hotelId, employeeId);
        return results.isEmpty() ? null : results.get(0);
    }

    @Override
    public List<HotelEmployee> getAllHotelEmployees() {
        return jdbcTemplate.query("SELECT * FROM hotel_employees", new HotelEmployeeMapper());
    }
/*
	@Override
	public boolean deleteHotelEmployee(long id) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public HotelEmployee getHotelEmployeeById(long id) {
		// TODO Auto-generated method stub
		return null;
	}
*/
	
}
