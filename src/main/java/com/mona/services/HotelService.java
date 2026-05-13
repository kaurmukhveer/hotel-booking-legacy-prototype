package com.mona.services;

import java.util.List;
import com.mona.models.Hotel;
import com.mona.data.HotelDAOInterface;

public class HotelService implements HotelServiceInterface {
    private HotelDAOInterface hotelDAO;

    @Override
    public List<Hotel> getAllHotels() {
        return hotelDAO.getAllHotels();
    }

    @Override
    public Hotel getHotelById(int id) {
        return hotelDAO.getHotelById(id);
    }

    @Override
    public List<Hotel> searchHotels(String searchTerm) {
        return hotelDAO.searchHotels(searchTerm);
    }

  
    @Override
    public boolean deleteHotel(int id) {
        return hotelDAO.deleteHotel(id);
    }

   

	@Override
	public boolean createHotel(Hotel hotel) {
		return hotelDAO.addHotel(hotel);
	}

	@Override
	public boolean updateHotel(int id ,Hotel hotel) {
		return hotelDAO.updateHotel( id ,hotel);
	}

	
}

