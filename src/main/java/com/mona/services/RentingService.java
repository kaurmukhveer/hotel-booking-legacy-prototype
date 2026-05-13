package com.mona.services;


import java.sql.Date;
import java.util.List;
import com.mona.data.RentingDAOInterface;
import com.mona.models.Renting;

public class RentingService implements RentingServiceInterface {
    private RentingDAOInterface rentingDAO;

    @Override
    public List<Renting> getAllRentings() {
        return rentingDAO.getAllRentings();
    }

    @Override
    public Renting getRentingById(long id) {
    	 return rentingDAO.getRentingById(id);
    }

    @Override
    public boolean addRenting(Renting renting) {
        return rentingDAO.addRenting(renting);
    }

    @Override
    public boolean updateRenting(long id,Renting renting) {
        return rentingDAO.updateRenting(id ,renting);
    }

    @Override
    public boolean deleteRenting(long id) {
        return rentingDAO.deleteRenting(id);
    }



    public void setRentingDAO(RentingDAOInterface rentingDAO) {
        this.rentingDAO = rentingDAO;
    }


	@Override
	public List<Renting> getRentingsByCustomerId(Long customerId) {
		// TODO Auto-generated method stub
		 return rentingDAO.getRentingsByCustomerId(customerId);
	}

	@Override
	public List<Renting> getRentingsByRoomId(Long roomId) {
		// TODO Auto-generated method stub
		return rentingDAO.getRentingsByRoomId(roomId);
	}

	@Override
	public List<Renting> getRentingsByDate(Date startDate, Date endDate) {
		// TODO Auto-generated method stub
		 return rentingDAO.getRentingsByDate(startDate,endDate);
	}

	

	


}

