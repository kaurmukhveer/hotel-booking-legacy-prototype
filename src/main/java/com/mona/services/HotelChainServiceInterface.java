package com.mona.services;

import java.util.List;

import com.mona.models.HotelChain;

public interface HotelChainServiceInterface {
    
    boolean updateHotelChain(int id,HotelChain hotelChain);
    HotelChain getHotelChainById(int chainId);
    List<HotelChain> getAllHotelChains();
	List<HotelChain> searchHotelChains(String searchTerm);
	boolean addHotelChain(HotelChain newHotelChain);
	boolean deleteHotelChain(int id);
}

