package com.mona.data;

import java.sql.Date;
import java.util.List;
import com.mona.models.Renting;

public interface RentingDAOInterface {
    boolean addRenting(Renting renting);
    boolean deleteRenting(long rentingId);
    Renting getRentingById(long rentingId);
    List<Renting> getAllRentings();
    List<Renting> getRentingsByCustomerId(long customerId);
    List<Renting> searchRentings(String searchTerm);
	List<Renting> getRentingsByRoomId(Long roomId);
	List<Renting> getRentingsByDate(Date startDate, Date endDate);
	boolean updateRenting(long id,Renting renting);
}

