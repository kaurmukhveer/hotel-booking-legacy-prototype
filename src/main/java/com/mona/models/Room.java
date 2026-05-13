package com.mona.models;

import javax.persistence.*;

@Entity
@Table(name = "Rooms")
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long roomId;

    @ManyToOne
    @JoinColumn(name = "hotel_id")
    private Hotel hotel;

    private double price;
    private String amenities;
    private String capacity;
    private boolean seaView;
    private boolean mountainView;
    private boolean extendable;
    private String problems;
    
    
    
    
    
    
	public Room() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	public Room(Long roomId, Hotel hotel, double price, String amenities, String capacity, boolean seaView,
			boolean mountainView, boolean extendable, String problems) {
		super();
		this.roomId = roomId;
		this.hotel = hotel;
		this.price = price;
		this.amenities = amenities;
		this.capacity = capacity;
		this.seaView = seaView;
		this.mountainView = mountainView;
		this.extendable = extendable;
		this.problems = problems;
	}

    

	public Long getRoomId() {
		return roomId;
	}
	public void setRoomId(Long roomId) {
		this.roomId = roomId;
	}
	public Hotel getHotel() {
		return hotel;
	}
	public void setHotel(Hotel hotel) {
		this.hotel = hotel;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public String getAmenities() {
		return amenities;
	}
	public void setAmenities(String amenities) {
		this.amenities = amenities;
	}
	public String getCapacity() {
		return capacity;
	}
	public void setCapacity(String capacity) {
		this.capacity = capacity;
	}
	public boolean isSeaView() {
		return seaView;
	}
	public void setSeaView(boolean seaView) {
		this.seaView = seaView;
	}
	public boolean isMountainView() {
		return mountainView;
	}
	public void setMountainView(boolean mountainView) {
		this.mountainView = mountainView;
	}
	public boolean isExtendable() {
		return extendable;
	}
	public void setExtendable(boolean extendable) {
		this.extendable = extendable;
	}
	public String getProblems() {
		return problems;
	}
	public void setProblems(String problems) {
		this.problems = problems;
	}



	@Override
	public String toString() {
		return "Room [roomId=" + roomId + ", hotel=" + hotel + ", price=" + price + ", amenities=" + amenities
				+ ", capacity=" + capacity + ", seaView=" + seaView + ", mountainView=" + mountainView + ", extendable="
				+ extendable + ", problems=" + problems + "]";
	}

    // Getters and setters
    
}
