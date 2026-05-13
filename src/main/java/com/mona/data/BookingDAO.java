package com.mona.data;

import java.sql.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import com.mona.models.Booking;
import com.mona.models.BookingMapper;

@Repository
public class BookingDAO implements BookingDAOInterface {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public boolean addBooking(Booking booking) {
        String sql = "INSERT INTO bookings (room_id, customer_id, start_date, end_date, is_archived) VALUES (?, ?, ?, ?, ?)";
        int rowsAffected = jdbcTemplate.update(sql, booking.getRoom().getRoomId(), booking.getCustomer().getCustomerId(), booking.getStartDate(), booking.getEndDate(), booking.isArchived());
        return rowsAffected > 0;
    }

    @Override
    public boolean updateBooking(long id,Booking booking) {
        String sql = "UPDATE bookings SET room_id=?, customer_id=?, start_date=?, end_date=?, is_archived=? WHERE booking_id=?";
        int rowsAffected = jdbcTemplate.update(sql, booking.getRoom().getRoomId(), booking.getCustomer().getCustomerId(), booking.getStartDate(), booking.getEndDate(), booking.isArchived(), id);
        return rowsAffected > 0;
    }

    @Override
    public boolean deleteBooking(long bookingId) {
        String sql = "DELETE FROM bookings WHERE booking_id=?";
        int rowsAffected = jdbcTemplate.update(sql, bookingId);
        return rowsAffected > 0;
    }

    @Override
    public Booking getBookingById(long bookingId) {
        String sql = "SELECT * FROM bookings WHERE booking_id=?";
        return jdbcTemplate.queryForObject(sql, new BookingMapper(), bookingId);
    }

    @Override
    public List<Booking> getAllBookings() {
        String sql = "SELECT * FROM bookings";
        return jdbcTemplate.query(sql, new BookingMapper());
    }

    @Override
    public List<Booking> getBookingsByCustomerId(long customerId) {
        String sql = "SELECT * FROM bookings WHERE customer_id=?";
        return jdbcTemplate.query(sql, new BookingMapper(), customerId);
    }

    @Override
    public List<Booking> searchBookings(String searchTerm) {
        String sql = "SELECT * FROM bookings WHERE booking_id LIKE ?";
        return jdbcTemplate.query(sql, new BookingMapper(), "%" + searchTerm + "%");
    }
    @Override
    public List<Booking> getBookingsByRoomId(Long roomId) {
        String sql = "SELECT * FROM bookings WHERE room_id = ?";
        return jdbcTemplate.query(sql, new BookingMapper(), roomId);
    }

    @Override
    public List<Booking> getBookingsByDate(Date startDate, Date endDate) {
        String sql = "SELECT * FROM bookings WHERE start_date >= ? AND end_date <= ?";
        return jdbcTemplate.query(sql, new BookingMapper(), startDate, endDate);
    }
}

