package com.qsp.HotelManagementSystem.dto;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Resturant {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int resturantid;
	private String resturantname;
	private String resturantEmail;
	private long resturantphone;
	private String resturentGST;
	@OneToMany(cascade = CascadeType.ALL)
	private List<Branch> branch;
	
	public List<Branch> getBranch() {
		return branch;
	}
	public void setBranch(List<Branch> branch) {
		this.branch = branch;
	}
	public int getResturantid() {
		return resturantid;
	}
	public void setResturantid(int resturantid) {
		this.resturantid = resturantid;
	}
	public String getResturantname() {
		return resturantname;
	}
	public void setResturantname(String resturantname) {
		this.resturantname = resturantname;
	}
	public String getResturantEmail() {
		return resturantEmail;
	}
	public void setResturantEmail(String resturantEmail) {
		this.resturantEmail = resturantEmail;
	}
	public long getResturantphone() {
		return resturantphone;
	}
	public void setResturantphone(long resturantphone) {
		this.resturantphone = resturantphone;
	}
	public String getResturentGST() {
		return resturentGST;
	}
	public void setResturentGST(String resturentGST) {
		this.resturentGST = resturentGST;
	}
	

}
