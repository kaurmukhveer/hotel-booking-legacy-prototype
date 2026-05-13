package com.mona.data;

import java.sql.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.mona.models.BookingMapper;
import com.mona.models.Renting;
import com.mona.models.RentingMapper;

@Repository
public class RentingDAO implements RentingDAOInterface {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public boolean addRenting(Renting renting) {
        String sql = "INSERT INTO rentings (room_id, customer_id, start_date, end_date, check_in_employee_id) VALUES (?, ?, ?, ?, ?)";
        int rowsAffected = jdbcTemplate.update(sql, renting.getRoom().getRoomId(), renting.getCustomer().getCustomerId(), renting.getStartDate(), renting.getEndDate(), renting.getCheckInEmployee().getEmployeeId());
        return rowsAffected > 0;
    }

    @Override
    public boolean updateRenting (long id,Renting renting) {
        String sql = "UPDATE rentings SET room_id=?, customer_id=?, start_date=?, end_date=?, check_in_employee_id=? WHERE renting_id=?";
        int rowsAffected = jdbcTemplate.update(sql, renting.getRoom().getRoomId(), renting.getCustomer().getCustomerId(), renting.getStartDate(), renting.getEndDate(), renting.getCheckInEmployee().getEmployeeId(), id);
        return rowsAffected > 0;
    }

    @Override
    public boolean deleteRenting(long rentingId) {
        String sql = "DELETE FROM rentings WHERE renting_id=?";
        int rowsAffected = jdbcTemplate.update(sql, rentingId);
        return rowsAffected > 0;
    }

    @Override
    public Renting getRentingById(long rentingId) {
        String sql = "SELECT * FROM rentings WHERE renting_id=?";
        return jdbcTemplate.queryForObject(sql, new RentingMapper(), rentingId);
    }

    @Override
    public List<Renting> getAllRentings() {
        String sql = "SELECT * FROM rentings";
        return jdbcTemplate.query(sql, new RentingMapper());
    }

    @Override
    public List<Renting> getRentingsByCustomerId(long customerId) {
        String sql = "SELECT * FROM rentings WHERE customer_id=?";
        return jdbcTemplate.query(sql, new RentingMapper(), customerId);
    }

    @Override
    public List<Renting> searchRentings(String searchTerm) {
        String sql = "SELECT * FROM rentings WHERE renting_id LIKE ?";
        return jdbcTemplate.query(sql, new RentingMapper(), "%" + searchTerm + "%");
    }

	@Override
	public List<Renting> getRentingsByRoomId(Long roomId) {
		String sql = "SELECT * FROM rentings WHERE room_id=?";
        return jdbcTemplate.query(sql, new RentingMapper(), roomId);
	}

	@Override
	public List<Renting> getRentingsByDate(Date startDate, Date endDate) {
		String sql = "SELECT * FROM bookings WHERE start_date >= ? AND end_date <= ?";
        return jdbcTemplate.query(sql, new RentingMapper(), startDate, endDate);
	}
}

