package com.mona.data;

import java.sql.Date;
import java.util.List;
import com.mona.models.Booking;

public interface BookingDAOInterface {
    boolean addBooking(Booking booking);
    boolean updateBooking(long id,Booking booking);
    boolean deleteBooking(long bookingId);
    Booking getBookingById(long bookingId);
    List<Booking> getAllBookings();
    List<Booking> getBookingsByCustomerId(long customerId);
    List<Booking> searchBookings(String searchTerm);
	List<Booking> getBookingsByRoomId(Long roomId);
	List<Booking> getBookingsByDate(Date startDate, Date endDate);
}

