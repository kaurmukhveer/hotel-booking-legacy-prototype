package com.mona.services;

import java.util.List;

import com.mona.data.EmployeeDAOInterface;
import com.mona.models.Employee;

public class EmployeeService implements EmployeeBusinessServiceInterface {

	private EmployeeDAOInterface employeeDAO;

    @Override
    public List<Employee> getAllEmployees() {
        return employeeDAO.getAllEmployees();
    }

    @Override
    public Employee getById(int id) {
        return employeeDAO.getEmployeeById(id);
    }

    @Override
    public List<Employee> searchEmployees(String searchTerm) {
        return employeeDAO.searchEmployee(searchTerm);
    }

    @Override
    public boolean addEmployee(Employee newEmployee) {
        return employeeDAO.addEmployee(newEmployee);
    }

    @Override
    public boolean deleteEmployee(int id) {
        return employeeDAO.deleteEmployee(id);
    }

    @Override
    public boolean updateEmployee(int idToUpdate, Employee updatedEmployee) {
        return employeeDAO.updateEmployee(updatedEmployee);
    }

    // Additional methods if needed

    public void setEmployeeDAO(EmployeeDAOInterface employeeDAO) {
        this.employeeDAO = employeeDAO;
    }

	@Override
	public void test() {
		// TODO Auto-generated method stub
		System.out.println("Employee Service works");
	}

	@Override
	public void init() {
		// TODO Auto-generated method stub
		System.out.println("Initialized for OBS");
	}

	@Override
	public void destroy() {
		// TODO Auto-generated method stub
		System.out.println("destroyed for OBS");
	}



	@Override
	public boolean checkCredentials(String username, String password) {
		return employeeDAO.checkCredentials (username,password);
	}

}
