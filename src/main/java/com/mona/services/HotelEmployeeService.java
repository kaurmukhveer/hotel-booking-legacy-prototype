package com.mona.services;

import java.util.List;
import com.mona.models.HotelEmployee;
import com.mona.data.HotelEmployeeDAOInterface;

public class HotelEmployeeService implements HotelEmployeeServiceInterface {
    private HotelEmployeeDAOInterface hotelEmployeeDAO;

    @Override
    public boolean addHotelEmployee(HotelEmployee hotelEmployee) {
        return hotelEmployeeDAO.addHotelEmployee(hotelEmployee);
    }

    @Override
    public boolean updateHotelEmployee(int id,int employeeId,HotelEmployee hotelEmployee) {
        return hotelEmployeeDAO.updateHotelEmployee(id , employeeId,hotelEmployee);
    }

    @Override
    public boolean deleteHotelEmployee(int hotelId, int employeeId) {
        return hotelEmployeeDAO.deleteHotelEmployee(hotelId, employeeId);
    }

    @Override
    public HotelEmployee getHotelEmployeeById(int hotelId, int employeeId) {
        return hotelEmployeeDAO.getHotelEmployeeById(hotelId, employeeId);
    }

    @Override
    public List<HotelEmployee> getAllHotelEmployees() {
        return hotelEmployeeDAO.getAllHotelEmployees();
    }
}

