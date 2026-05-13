package com.mona.data;

import java.util.List;
import com.mona.models.Hotel;

public interface HotelDAOInterface {
    boolean addHotel(Hotel hotel);
    boolean updateHotel(int id,Hotel hotel);
    boolean deleteHotel(int hotelId);
    
    List<Hotel> getAllHotels();
    List<Hotel> searchHotels(String searchTerm);
	Hotel getHotelById(int id);
}
