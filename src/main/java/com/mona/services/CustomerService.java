package com.mona.services;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.mona.data.CustomerDAOInterface;

import com.mona.models.Customer;
@Repository
public class CustomerService implements CustomerBusinessServiceInterface {
	CustomerDAOInterface customerDAO;
	@Override
	public void test() {
		// TODO Auto-generated method stub
		System.out.println("OrderBusinessService works");
	}

	@Override
	public List<Customer> getAllCustomers() {
		// TODO Auto-generated method stub
		return customerDAO.getAllCustomers();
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
	public Customer getById(int id) {
		// TODO Auto-generated method stub
		return customerDAO.getCustomerById(id);
	}

	@Override
	public List<Customer> searchCustomers(String searchTerm) {
		// TODO Auto-generated method stub
		return customerDAO.searchCustomers(searchTerm);
	}

	@Override
	public boolean addCustomer(Customer newCustomer) {
		// TODO Auto-generated method stub
		return customerDAO.addCustomer(newCustomer);
	}

	@Override
	public boolean deleteCustomer(int id) {
		// TODO Auto-generated method stub
		return customerDAO.deleteCustomer(id);
	}

	@Override
	public boolean updateCustomer(int idToUpdate, Customer updateCustromer) {
		// TODO Auto-generated method stub
		return customerDAO.updateCustomer(updateCustromer);
	}

	@Override
	public boolean checkCredentials(String username, String password) {
		// TODO Auto-generated method stub
		return customerDAO.checkCredentials(username,password);
	}

	@Override
	public Customer getCustomerByUsername(String username) {
		// TODO Auto-generated method stub
		return customerDAO.getCustomerByUsername( username);
	}

}
