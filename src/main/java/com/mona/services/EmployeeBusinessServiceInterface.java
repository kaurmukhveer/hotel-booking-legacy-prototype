package com.mona.services;
import java.util.List;


import com.mona.models.Employee;
public interface EmployeeBusinessServiceInterface {
	//to print confirmation message
		public void test();
		
		public List<Employee> getAllEmployees();
		
		public void init();
		
		public void destroy();	

		
		public Employee  getById(int id);
		
		
		
		public boolean addEmployee(Employee newEmployee);
		
		public boolean deleteEmployee(int id);
	    
		public boolean updateEmployee (int idToUpdate, Employee updateEmployee );

		List<Employee> searchEmployees(String searchTerm);

		public boolean checkCredentials(String username, String password);
}
