package com.mona.data;
import com.mona.models.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mona.models.Customer;
import com.mona.models.CustomerMapper;
import com.mona.models.Employee;
import javax.sql.DataSource;

@Repository
public class EmployeeDAO implements EmployeeDAOInterface {
    @Autowired
    DataSource dataSource;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public boolean addEmployee(Employee employee) {
        String sql = "INSERT INTO employees (full_name, address, ssn_sin) VALUES (?, ?, ?)";
        int rowsAffected = jdbcTemplate.update(sql, employee.getFullName(), employee.getAddress(), employee.getSsnSin());
        return rowsAffected > 0;
    }

    @Override
    public boolean updateEmployee(Employee employee) {
        String sql = "UPDATE employees SET full_name=?, address=?, ssn_sin=? WHERE employee_id=?";
        int rowsAffected = jdbcTemplate.update(sql, employee.getFullName(), employee.getAddress(), employee.getSsnSin(), employee.getEmployeeId());
        return rowsAffected > 0;
    }

    @Override
    public boolean deleteEmployee(int employeeId) {
        String sql = "DELETE FROM employees WHERE employee_id=?";
        int rowsAffected = jdbcTemplate.update(sql, employeeId);
        return rowsAffected > 0;
    }

    @Override
    public Employee getEmployeeById(int employeeId) {
        List<Employee> results = jdbcTemplate.query("SELECT * FROM employees WHERE employee_id =?", new EmployeeMapper(), employeeId);
        return results.isEmpty() ? null : results.get(0);
    }

    @Override
    public List<Employee> getAllEmployees() {
        List<Employee> results = jdbcTemplate.query("SELECT * FROM employees", new EmployeeMapper());
        return results;
    }

	@Override
	public List<Employee> searchEmployee(String searchTerm) {
		// TODO Auto-generated method stub
		List<Employee> results = jdbcTemplate.query("SELECT * FROM employees WHERE full_name LIKE ?", new EmployeeMapper(), "%" +searchTerm+"%");
		return results;
	}


    private static final String CHECK_CREDENTIALS_QUERY = "SELECT COUNT(*) FROM employees WHERE username = ? AND password = ?";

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
}
