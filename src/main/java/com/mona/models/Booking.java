package com.mona.models;

import java.sql.Date;

import javax.persistence.*;

@Entity
@Table(name = "Bookings")
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookingId;

    @ManyToOne
    @JoinColumn(name = "room_id")
    private Room room;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    private Date startDate;
    private Date endDate;
    private boolean isArchived;
    
    
    
    
    
	public Booking(Long bookingId, Room room, Customer customer, Date startDate, Date endDate, boolean isArchived) {
		super();
		this.bookingId = bookingId;
		this.room = room;
		this.customer = customer;
		this.startDate = startDate;
		this.endDate = endDate;
		this.isArchived = isArchived;
	}
	public Booking() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Long getBookingId() {
		return bookingId;
	}
	public void setBookingId(Long bookingId) {
		this.bookingId = bookingId;
	}
	public Room getRoom() {
		return room;
	}
	public void setRoom(Room room) {
		this.room = room;
	}
	public Customer getCustomer() {
		return customer;
	}
	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
	public Date getStartDate() {
		return startDate;
	}
	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}
	public Date getEndDate() {
		return endDate;
	}
	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}
	public boolean isArchived() {
		return isArchived;
	}
	public void setArchived(boolean isArchived) {
		this.isArchived = isArchived;
	}
	@Override
	public String toString() {
		return "Booking [bookingId=" + bookingId + ", room=" + room + ", customer=" + customer + ", startDate="
				+ startDate + ", endDate=" + endDate + ", isArchived=" + isArchived + "]";
	}

    // Getters and setters
}

