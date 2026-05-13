package com.mona.models;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

public class CustomerMapper implements RowMapper<Customer> {

	@Override
	public Customer mapRow(ResultSet rs, int rowNum) throws SQLException {
		// TODO Auto-generated method stub
		Customer customer = new Customer(rs.getInt("Customer_id"),rs.getString("user_name"),rs.getString("password"), rs.getString("full_name"), rs.getString("address"), rs.getString("id_type"), rs.getDate("registration_date"));
		return customer;
	}

}
