package com.mona.models;

import java.sql.Date;

import javax.persistence.*;

@Entity
@Table(name = "Rentings")
public class Renting {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long rentingId;

    @ManyToOne
    @JoinColumn(name = "room_id")
    private Room room;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    private Date startDate;
    private Date endDate;

    @ManyToOne
    @JoinColumn(name = "check_in_employee_id")
    private Employee checkInEmployee;
    
    
    

	public Renting() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Renting(Long rentingId, Room room, Customer customer, Date startDate, Date endDate,
			Employee checkInEmployee) {
		super();
		this.rentingId = rentingId;
		this.room = room;
		this.customer = customer;
		this.startDate = startDate;
		this.endDate = endDate;
		this.checkInEmployee = checkInEmployee;
	}

	public Long getRentingId() {
		return rentingId;
	}

	public void setRentingId(Long rentingId) {
		this.rentingId = rentingId;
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

	public Employee getCheckInEmployee() {
		return checkInEmployee;
	}

	public void setCheckInEmployee(Employee checkInEmployee) {
		this.checkInEmployee = checkInEmployee;
	}

	@Override
	public String toString() {
		return "Renting [rentingId=" + rentingId + ", room=" + room + ", customer=" + customer + ", startDate="
				+ startDate + ", endDate=" + endDate + ", checkInEmployee=" + checkInEmployee + "]";
	}

    // Getters and setters
}
