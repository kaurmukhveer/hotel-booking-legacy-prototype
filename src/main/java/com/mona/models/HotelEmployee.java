package com.mona.models;

import javax.persistence.*;

@Entity
@Table(name = "HotelEmployees")
public class HotelEmployee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "hotel_id")
    private Hotel hotel;

    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;

    @ManyToOne
    @JoinColumn(name = "role_id")
    private Role role;

	public HotelEmployee() {
		super();
		// TODO Auto-generated constructor stub
	}

	public HotelEmployee(Long id, Hotel hotel, Employee employee, Role role) {
		super();
		this.id = id;
		this.hotel = hotel;
		this.employee = employee;
		this.role = role;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Hotel getHotel() {
		return hotel;
	}

	public void setHotel(Hotel hotel) {
		this.hotel = hotel;
	}

	public Employee getEmployee() {
		return employee;
	}

	public void setEmployee(Employee employee) {
		this.employee = employee;
	}

	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}

	@Override
	public String toString() {
		return "HotelEmployee [id=" + id + ", hotel=" + hotel + ", employee=" + employee + ", role=" + role + "]";
	}

    // Getters and setters
}

