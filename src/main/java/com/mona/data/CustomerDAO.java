package com.mona.data;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
//import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
//import java.sql.ResultSet;
//import java.sql.SQLException;
import java.util.List;
import com.mona.models.*;
import javax.sql.DataSource;

@Repository
public class CustomerDAO implements CustomerDAOInterface {
	 @Autowired
	DataSource dataSource;
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public boolean addCustomer(Customer customer) {
        String sql = "INSERT INTO customers (name, address) VALUES (?, ?)";
        int rowsAffected = jdbcTemplate.update(sql, customer.getFullName(), customer.getAddress());
        return rowsAffected > 0;
    }
    
    

    @Override
    public boolean updateCustomer(Customer customer) {
        String sql = "UPDATE customers SET name=?, address=? WHERE id=?";
        int rowsAffected= jdbcTemplate.update(sql, customer.getFullName(), customer.getAddress(), customer.getCustomerId());
        return rowsAffected > 0;
    }

    @Override
    public boolean deleteCustomer(int customerId) {
        String sql = "DELETE FROM customers WHERE id=?";
        int rowsAffected = jdbcTemplate.update(sql, customerId);
        return rowsAffected > 0;
    }

   
    @Override
	public Customer getCustomerById(int id) {
		// TODO Auto-generated method stub
		List<Customer> results = jdbcTemplate.query("SELECT * FROM customers WHERE ID =?", new CustomerMapper(), id);
		if(results.size()>0)
		{
			return results.get(0);
			}
		return null;
	}
    
    @Override
	public List<Customer> searchCustomers(String searchTerm) {
		// TODO Auto-generated method stub
		List<Customer> results = jdbcTemplate.query("SELECT * FROM customers WHERE full_name LIKE ?", new CustomerMapper(), "%" +searchTerm+"%");
		return results;
	}

    @Override
	public List<Customer> getAllCustomers() {
		// TODO Auto-generated method stub
		List<Customer> results = jdbcTemplate.query("SELECT * FROM customers", new CustomerMapper());
		return results;
	}



    private static final String CHECK_CREDENTIALS_QUERY = "SELECT COUNT(*) FROM customers WHERE username = ? AND password = ?";

    @Override
    public boolean checkCredentials(String username, String password) {
        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(CHECK_CREDENTIALS_QUERY)) {
            statement.setString(1, username);
            statement.setString(2, password);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    int count = resultSet.getInt(1);
                    return count > 0;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    /*
    @Override
    public boolean checkCredentials(String username, String password) {
        String sql = "SELECT COUNT(*) FROM customers WHERE username = ? AND password = ?";
        int count = jdbcTemplate.queryForObject(sql, Integer.class, username, password);
        return count > 0;
    }*/


    @Override
    public Customer getCustomerByUsername(String username) {
        List<Customer> results = jdbcTemplate.query("SELECT * FROM customers WHERE username = ?", new CustomerMapper(), username);
        if (!results.isEmpty()) {
            return results.get(0);
        }
        return null;
    }

}

