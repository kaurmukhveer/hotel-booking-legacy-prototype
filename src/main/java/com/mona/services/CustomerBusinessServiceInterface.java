package com.mona.services;

import java.util.List;

import com.mona.models.Customer;



public interface CustomerBusinessServiceInterface {
	
	//to print confirmation message
	public void test();
	
	public List<Customer> getAllCustomers();
	
	public void init();
	
	public void destroy();	

	
	public Customer getById(int id);
	
	public List<Customer> searchCustomers(String searchTerm);
	
	public boolean addCustomer(Customer newCustomer);
	
	public boolean deleteCustomer(int id);
    
	public boolean updateCustomer(int idToUpdate, Customer updateCustromer);
	boolean checkCredentials(String username, String password);
	Customer getCustomerByUsername(String username);
}
