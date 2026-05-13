package com.mona.models;

import javax.persistence.*;

@Entity
@Table(name = "Hotels")
public class Hotel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long hotelId;

    @ManyToOne
    @JoinColumn(name = "chain_id")
    private HotelChain chain;

    private String name;
    private String category;
    private String address;
    private String contactEmail;
    private String contactPhone;
    private int totalRooms;
    
    
    
    
	public Hotel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Hotel(Long hotelId, HotelChain chain, String name, String category, String address, String contactEmail,
			String contactPhone, int totalRooms) {
		super();
		this.hotelId = hotelId;
		this.chain = chain;
		this.name = name;
		this.category = category;
		this.address = address;
		this.contactEmail = contactEmail;
		this.contactPhone = contactPhone;
		this.totalRooms = totalRooms;
	}
	
	public Hotel(Long hotelId) {
		super();
		this.hotelId = hotelId;
		
	}
	
	public Long getHotelId() {
		return hotelId;
	}
	public void setHotelId(Long hotelId) {
		this.hotelId = hotelId;
	}
	public HotelChain getChain() {
		return chain;
	}
	public void setChain(HotelChain chain) {
		this.chain = chain;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getContactEmail() {
		return contactEmail;
	}
	public void setContactEmail(String contactEmail) {
		this.contactEmail = contactEmail;
	}
	public String getContactPhone() {
		return contactPhone;
	}
	public void setContactPhone(String contactPhone) {
		this.contactPhone = contactPhone;
	}
	public int getTotalRooms() {
		return totalRooms;
	}
	public void setTotalRooms(int totalRooms) {
		this.totalRooms = totalRooms;
	}
	@Override
	public String toString() {
		return "Hotel [hotelId=" + hotelId + ", chain=" + this.chain + ", name=" + name + ", category=" + category
				+ ", address=" + address + ", contactEmail=" + contactEmail + ", contactPhone=" + contactPhone
				+ ", totalRooms=" + totalRooms + "]";
	}

    // Getters and setters
	
}
