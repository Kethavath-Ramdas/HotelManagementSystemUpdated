package com.qsp.HotelManagementSystem.dto;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Foodorder {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int foodorderid;
	private String foodordertype;
	private int foodorderQulatiy;
	private double foodorderGST;
	private double foodorderprice;
	@OneToOne(cascade = CascadeType.ALL)
	Payment payment;
	public Payment getPayment() {
		return payment;
	}
	public void setPayment(Payment payment) {
		this.payment = payment;
	}
	public int getFoodorderid() {
		return foodorderid;
	}
	public void setFoodorderid(int foodorderid) {
		this.foodorderid = foodorderid;
	}
	public String getFoodordertype() {
		return foodordertype;
	}
	public void setFoodordertype(String foodordertype) {
		this.foodordertype = foodordertype;
	}
	public int getFoodorderQulatiy() {
		return foodorderQulatiy;
	}
	public void setFoodorderQulatiy(int foodorderQulatiy) {
		this.foodorderQulatiy = foodorderQulatiy;
	}
	public double getFoodorderGST() {
		return foodorderGST;
	}
	public void setFoodorderGST(double foodorderGST) {
		this.foodorderGST = foodorderGST;
	}
	public double getFoodorderprice() {
		return foodorderprice;
	}
	public void setFoodorderprice(double foodorderprice) {
		this.foodorderprice = foodorderprice;
	}
	

}
