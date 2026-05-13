package com.mona.services;

import java.util.List;

import com.mona.models.Hotel;

public interface HotelServiceInterface {
    boolean createHotel(Hotel hotel);
    boolean updateHotel(int id,Hotel hotel);
    Hotel getHotelById(int hotelId);
    List<Hotel> getAllHotels();
	List<Hotel> searchHotels(String searchTerm);
	boolean deleteHotel(int id);
}

