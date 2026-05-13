package com.mona.data;

import java.util.List;


import com.mona.models.Employee;

public interface EmployeeDAOInterface {
	 boolean addEmployee(Employee employee);
	    boolean updateEmployee(Employee employee);
	    boolean deleteEmployee(int employee);
	    Employee getEmployeeById(int employeeId);
	    List<Employee> getAllEmployees();
		List<Employee> searchEmployee(String searchTerm);
		boolean checkCredentials(String username, String password);
}
