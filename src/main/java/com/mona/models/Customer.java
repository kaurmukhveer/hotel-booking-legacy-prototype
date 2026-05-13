package com.mona.models;

import java.sql.Date;

import javax.persistence.*;

@Entity
@Table(name = "Customers")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int customerId;
    
    private String username;
    private String password;

    private String fullName;
    private String address;
    private String idType;
    private Date registrationDate;
    
    
    
    
    
    
	public Customer(int customerId,String username, String password, String fullName, String address, String idType, Date registrationDate) {
		super();
		this.customerId = customerId;
		this.username = username;
	    this.password = password;
		this.fullName = fullName;
		this.address = address;
		this.idType = idType;
		this.registrationDate = registrationDate;
	}


	public Customer() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	public int getCustomerId() {
		return customerId;
	}
	public void setCustomerId(int customerId) {
		this.customerId = customerId;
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
	public String getIdType() {
		return idType;
	}
	public void setIdType(String idType) {
		this.idType = idType;
	}
	public Date getRegistrationDate() {
		return registrationDate;
	}
	public void setRegistrationDate(Date registrationDate) {
		this.registrationDate = registrationDate;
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


	@Override
	public String toString() {
		return "Customer [customerId=" + customerId + ", username=" + username + ", password=" + password
				+ ", fullName=" + fullName + ", address=" + address + ", idType=" + idType + ", registrationDate="
				+ registrationDate + "]";
	}




	

    // Getters and setters
}

