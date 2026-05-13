package com.mona.data;
import java.util.List;

import com.mona.models.Customer;
public interface CustomerDAOInterface {
	 boolean addCustomer(Customer customer);
	    boolean updateCustomer(Customer customer);
	    boolean deleteCustomer(int customerId);
	    Customer getCustomerById(int customerId);
	    List<Customer> getAllCustomers();
		List<Customer> searchCustomers(String searchTerm);
		boolean checkCredentials(String username, String password);
		Customer getCustomerByUsername(String username);

}
