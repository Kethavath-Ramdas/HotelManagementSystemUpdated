package com.qsp.HotelManagementSystem.dto;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Manager {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int managerid;
	private String managarname;
	private double managerSalary;
	private long managerphone;
	private int managerYOE;
	
	
	  // ---- Security fields (ADD THESE) ----
    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String role; // ROLE_OWNER
    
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
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public int getManagerid() {
		return managerid;
	}
	public void setManagerid(int managerid) {
		this.managerid = managerid;
	}
	public String getManagarname() {
		return managarname;
	}
	public void setManagarname(String managarname) {
		this.managarname = managarname;
	}
	public double getManagerSalary() {
		return managerSalary;
	}
	public void setManagerSalary(double managerSalary) {
		this.managerSalary = managerSalary;
	}
	public long getManagerphone() {
		return managerphone;
	}
	public void setManagerphone(long managerphone) {
		this.managerphone = managerphone;
	}
	public int getManagerYOE() {
		return managerYOE;
	}
	public void setManagerYOE(int managerYOE) {
		this.managerYOE = managerYOE;
	}
	

}
