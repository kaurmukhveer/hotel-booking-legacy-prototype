package com.mona.services;

import java.util.List;

import com.mona.models.HotelEmployee;

public interface HotelEmployeeServiceInterface {
    
    boolean updateHotelEmployee(int id,int employeeId,HotelEmployee hotelEmployee);    
    List<HotelEmployee> getAllHotelEmployees();
	boolean addHotelEmployee(HotelEmployee hotelEmployee);
	boolean deleteHotelEmployee(int hotelId, int employeeId);
	HotelEmployee getHotelEmployeeById(int hotelId, int employeeId);
}

