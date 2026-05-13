package com.mona.models;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

public class EmployeeMapper implements RowMapper<Employee> {

	@Override
	public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {
		Employee Employee = new Employee(rs.getInt("employee_id"),rs.getString("username"),rs.getString("password"), rs.getString("full_name"), rs.getString("address"), rs.getString("ssn_sin"));
		return Employee;
	}

}
