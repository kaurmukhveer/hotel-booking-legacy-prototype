package com.mona.data;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mona.models.HotelChain;


public interface HotelChainRepository extends JpaRepository<HotelChain, Long> {
    // Additional custom queries can be defined here if needed
    public List<HotelChain> getChains();
	
	public HotelChain getById(long id);
	
	public List<HotelChain> searchChains(String searchTerm);
	
	public long addChain(HotelChain newChain);
	
	public boolean deleteChain(long id);
    
	public HotelChain updateHotelChain(long idToUpdate, HotelChain updateChain);
	
}

