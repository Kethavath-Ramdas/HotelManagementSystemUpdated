package com.qsp.HotelManagementSystem.dto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Address {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int addressid;
	private int addressplotno;
	private String addresslandmark;
	private String addressStreet;
	private long addresspincode;
	private String addressState;
	private String addressCity;
	public int getAddressid() {
		return addressid;
	}
	public void setAddressid(int addressid) {
		this.addressid = addressid;
	}
	public int getAddressplotno() {
		return addressplotno;
	}
	public void setAddressplotno(int addressplotno) {
		this.addressplotno = addressplotno;
	}
	public String getAddresslandmark() {
		return addresslandmark;
	}
	public void setAddresslandmark(String addresslandmark) {
		this.addresslandmark = addresslandmark;
	}
	
	public String getAddressStreet() {
		return addressStreet;
	}
	public void setAddressStreet(String addressStreet) {
		this.addressStreet = addressStreet;
	}
	public long getAddresspincode() {
		return addresspincode;
	}
	public void setAddresspincode(long addresspincode) {
		this.addresspincode = addresspincode;
	}
	public String getAddressState() {
		return addressState;
	}
	public void setAddressState(String addressState) {
		this.addressState = addressState;
	}
	public String getAddressCity() {
		return addressCity;
	}
	public void setAddressCity(String addressCity) {
		this.addressCity = addressCity;
	}
	

}
