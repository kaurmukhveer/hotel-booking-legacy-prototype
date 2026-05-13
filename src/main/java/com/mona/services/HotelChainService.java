package com.mona.services;

import java.util.List;
import com.mona.models.HotelChain;
import com.mona.data.HotelChainDAOInterface;

public class HotelChainService implements HotelChainServiceInterface {
    private HotelChainDAOInterface hotelChainDAO;

    @Override
    public List<HotelChain> getAllHotelChains() {
        return hotelChainDAO.getAllHotelChains();
    }

    @Override
    public HotelChain getHotelChainById(int id) {
        return hotelChainDAO.getHotelChainById(id);
    }

    @Override
    public List<HotelChain> searchHotelChains(String searchTerm) {
        return hotelChainDAO.searchHotelChains(searchTerm);
    }

    @Override
    public boolean addHotelChain(HotelChain newHotelChain) {
        return hotelChainDAO.addHotelChain(newHotelChain);
    }

    @Override
    public boolean deleteHotelChain(int id) {
        return hotelChainDAO.deleteHotelChain(id);
    }

    @Override
    public boolean updateHotelChain( int id,HotelChain updatedHotelChain) {
        return hotelChainDAO.updateHotelChain( id ,updatedHotelChain);
    }
}

