package com.mona.services;

import java.sql.Date;
import java.util.List;

import com.mona.models.Renting;

public interface RentingServiceInterface {
     
    List<Renting> getRentingsByCustomerId(Long customerId);
    List<Renting> getRentingsByRoomId(Long roomId);
    List<Renting> getRentingsByDate(Date startDate, Date endDate);
    List<Renting> getAllRentings();
	Renting getRentingById(long id);
	boolean addRenting(Renting renting);
	boolean updateRenting(long id, Renting renting);
	boolean deleteRenting(long id);
}
