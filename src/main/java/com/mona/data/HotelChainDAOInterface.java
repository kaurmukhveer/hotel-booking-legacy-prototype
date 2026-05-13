package com.mona.data;

import java.util.List;
import com.mona.models.HotelChain;

public interface HotelChainDAOInterface {
    boolean addHotelChain(HotelChain hotelChain);
    boolean updateHotelChain(int id, HotelChain hotelChain);
    boolean deleteHotelChain(int chainId);
    HotelChain getHotelChainById(int chainId);
    List<HotelChain> getAllHotelChains();
    List<HotelChain> searchHotelChains(String searchTerm);
}

