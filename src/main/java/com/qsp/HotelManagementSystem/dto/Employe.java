package com.qsp.HotelManagementSystem.dto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Employe {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int employeid;
	private String employename;
	private double employesalary;
	private String employerole;
	private long employephone;
	private int employeYQE;
	public int getEmployeid() {
		return employeid;
	}
	public void setEmployeid(int employeid) {
		this.employeid = employeid;
	}
	public String getEmployename() {
		return employename;
	}
	public void setEmployename(String employename) {
		this.employename = employename;
	}
	public double getEmployesalary() {
		return employesalary;
	}
	public void setEmployesalary(double employesalary) {
		this.employesalary = employesalary;
	}
	public String getEmployerole() {
		return employerole;
	}
	public void setEmployerole(String employerole) {
		this.employerole = employerole;
	}
	public long getEmployephone() {
		return employephone;
	}
	public void setEmployephone(long employephone) {
		this.employephone = employephone;
	}
	public int getEmployeYQE() {
		return employeYQE;
	}
	public void setEmployeYQE(int employeYQE) {
		this.employeYQE = employeYQE;
	}

}
