package com.mona.services;

import java.sql.Date;
import java.util.List;

import com.mona.models.Booking;

public interface BookingServiceInterface {
    boolean createBooking(Booking booking);
    boolean updateBooking(long id, Booking booking);
    boolean cancelBooking(Long bookingId);
    Booking getBookingById(Long bookingId);
    List<Booking> getBookingsByCustomerId(Long customerId);
    List<Booking> getBookingsByRoomId(Long roomId);
    List<Booking> getBookingsByDate(Date startDate, Date endDate);
    List<Booking> getAllBookings();
}
