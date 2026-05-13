package com.mona.models;

import javax.persistence.*;

@Entity
@Table(name = "Employees")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int employeeId;
    private String username;
    private String password;
    private String fullName;
    private String address;
    private String ssnSin;
    
    
    
	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

	public Employee(int employeeId, String username, String password, String fullName, String address, String ssnSin) {
		super();
		this.employeeId = employeeId;
		this.username = username;
		this.password = password;
		this.fullName = fullName;
		this.address = address;
		this.ssnSin = ssnSin;
	}



	public String getUsername() {
		return username;
	}



	public void setUsername(String username) {
		this.username = username;
	}



	public String getPassword() {
		return password;
	}



	public void setPassword(String password) {
		this.password = password;
	}



	public int getEmployeeId() {
		return employeeId;
	}
	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}
	public String getFullName() {
		return fullName;
	}
	public void setFullName(String fullName) {
		this.fullName = fullName;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getSsnSin() {
		return ssnSin;
	}
	public void setSsnSin(String ssnSin) {
		this.ssnSin = ssnSin;
	}



	@Override
	public String toString() {
		return "Employee [employeeId=" + employeeId + ", username=" + username + ", password=" + password
				+ ", fullName=" + fullName + ", address=" + address + ", ssnSin=" + ssnSin + "]";
	}

	

    // Getters and setters
}

