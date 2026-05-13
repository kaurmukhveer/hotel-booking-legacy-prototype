package com.mona.models;

import javax.persistence.*;

@Entity
@Table(name = "HotelChains")
public class HotelChain {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long chainId;

    private String name;
    private String centralOfficeAddress;
    private String contactEmail;
    private String contactPhone;
    
    
    
	public HotelChain() {
		super();
		// TODO Auto-generated constructor stub
	}
	public HotelChain(Long chainId, String name, String centralOfficeAddress, String contactEmail,
			String contactPhone) {
		super();
		this.chainId = chainId;
		this.name = name;
		this.centralOfficeAddress = centralOfficeAddress;
		this.contactEmail = contactEmail;
		this.contactPhone = contactPhone;
	}
	public Long getChainId() {
		return chainId;
	}
	public void setChainId(Long chainId) {
		this.chainId = chainId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCentralOfficeAddress() {
		return centralOfficeAddress;
	}
	public void setCentralOfficeAddress(String centralOfficeAddress) {
		this.centralOfficeAddress = centralOfficeAddress;
	}
	public String getContactEmail() {
		return contactEmail;
	}
	public void setContactEmail(String contactEmail) {
		this.contactEmail = contactEmail;
	}
	public String getContactPhone() {
		return contactPhone;
	}
	public void setContactPhone(String contactPhone) {
		this.contactPhone = contactPhone;
	}
	@Override
	public String toString() {
		return "HotelChain [chainId=" + chainId + ", name=" + name + ", centralOfficeAddress=" + centralOfficeAddress
				+ ", contactEmail=" + contactEmail + ", contactPhone=" + contactPhone + "]";
	}

    // Getters and setters
}

