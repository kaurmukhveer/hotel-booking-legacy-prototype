package com.mona.services;



import java.sql.Date;
import java.util.List;

import com.mona.data.BookingDAOInterface;
import com.mona.models.Booking;

public class BookingService implements BookingServiceInterface {
    private BookingDAOInterface bookingDAO;

    public void setBookingDAO(BookingDAOInterface bookingDAO) {
        this.bookingDAO = bookingDAO;
    }

    @Override
    public boolean createBooking(Booking booking) {
        return bookingDAO.addBooking(booking);
    }

    @Override
    public boolean updateBooking(long id,Booking booking) {
        return bookingDAO.updateBooking(id ,booking);
    }

    @Override
    public boolean cancelBooking(Long bookingId) {
        return bookingDAO.deleteBooking(bookingId);
    }

    @Override
    public Booking getBookingById(Long bookingId) {
        return bookingDAO.getBookingById(bookingId);
    }

    @Override
    public List<Booking> getBookingsByCustomerId(Long customerId) {
        return bookingDAO.getBookingsByCustomerId(customerId);
    }

    @Override
    public List<Booking> getBookingsByRoomId(Long roomId) {
        return bookingDAO.getBookingsByRoomId(roomId);
    }

    @Override
    public List<Booking> getBookingsByDate(Date startDate, Date endDate) {
        return bookingDAO.getBookingsByDate(startDate, endDate);
    }

    @Override
    public List<Booking> getAllBookings() {
        return bookingDAO.getAllBookings();
    }

	
}

