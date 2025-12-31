package com.qsp.HotelManagementSystem.dto;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Customer {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int customerid;
	private String customerName;
	private long customerphone;
	private String customerEmail;
	@OneToMany(cascade =  CascadeType.ALL)
	private List<Foodorder> foodorder;
	
	public List<Foodorder> getFoodorder() {
		return foodorder;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public void setFoodorder(List<Foodorder> foodorder) {
		this.foodorder = foodorder;
	}
	public int getCustomerid() {
		return customerid;
	}
	public void setCustomerid(int customerid) {
		this.customerid = customerid;
	}

	public long getCustomerphone() {
		return customerphone;
	}
	public void setCustomerphone(long customerphone) {
		this.customerphone = customerphone;
	}
	public String getCustomerEmail() {
		return customerEmail;
	}
	public void setCustomerEmail(String customerEmail) {
		this.customerEmail = customerEmail;
	}
	

}
