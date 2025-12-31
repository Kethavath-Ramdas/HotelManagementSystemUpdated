package com.qsp.HotelManagementSystem.dto;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Owner {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int ownerid;
	private String ownername;
	private long ownerphone;
	private double ownernetworth;
	private String resturantName;
	
	public String getResturantName() {
		return resturantName;
	}
	public void setResturantName(String resturantName) {
		this.resturantName = resturantName;
	}
	@OneToOne(cascade =CascadeType.ALL)
	private Resturant resturant;
	
	@OneToOne
	  @JoinColumn(name = "user_detail_id", unique = true)
  
	
	private UserDetail userDetail;
	
	public UserDetail getUserDetail() {
		return userDetail;
	}
	public void setUserDetail(UserDetail userDetail) {
		this.userDetail = userDetail;
	}
	public Resturant getResturant() {
		return resturant;
	}
	public void setResturant(Resturant resturant) {
		this.resturant = resturant;
	}
	public int getOwnerid() {
		return ownerid;
	}
	public void setOwnerid(int ownerid) {
		this.ownerid = ownerid;
	}
	public String getOwnername() {
		return ownername;
	}
	public void setOwnername(String ownername) {
		this.ownername = ownername;
	}
	public long getOwnerphone() {
		return ownerphone;
	}
	public void setOwnerphone(long ownerphone) {
		this.ownerphone = ownerphone;
	}
	public double getOwnernetworth() {
		return ownernetworth;
	}
	public void setOwnernetworth(double ownernetworth) {
		this.ownernetworth = ownernetworth;
	}
	

}
