package com.mona.data;


import java.util.List;
import com.mona.models.HotelEmployee;

public interface HotelEmployeeDAOInterface {
    boolean addHotelEmployee(HotelEmployee hotelEmployee);
    boolean updateHotelEmployee(int id, int employeeId,HotelEmployee hotelEmployee);
   // boolean deleteHotelEmployee(long id);
    //HotelEmployee getHotelEmployeeById(long id);
    List<HotelEmployee> getAllHotelEmployees();
	boolean deleteHotelEmployee(int hotelId, int employeeId);
	HotelEmployee getHotelEmployeeById(int hotelId, int employeeId);
}

