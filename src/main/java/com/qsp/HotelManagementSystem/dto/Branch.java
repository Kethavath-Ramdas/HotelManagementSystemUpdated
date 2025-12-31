package com.qsp.HotelManagementSystem.dto;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Branch {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int branchid;
	private String branchname;
	private String branchemail;
	private long branchphone;
	@OneToOne(cascade = CascadeType.ALL)
	private Manager manager;
	@OneToOne(cascade = CascadeType.ALL)
	private Address address;
	@OneToOne(cascade = CascadeType.ALL)
private Menu menu;
@OneToMany(cascade = CascadeType.ALL)
private List<Customer>customer;
	@OneToMany(cascade = CascadeType.ALL)
	private List<Employe>employe;
	
	public List<Employe> getEmploye() {
		return employe;
	}

	public void setEmploye(List<Employe> employe) {
		this.employe = employe;
	}

	public List<Customer> getCustomer() {
	return customer;
}

public void setCustomer(List<Customer> customer) {
	this.customer = customer;
}

	public Menu getMenu() {
		return menu;
	}

	public void setMenu(Menu menu) {
		this.menu = menu;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	public Manager getManager() {
		return manager;
	}

	public void setManager(Manager manager) {
		this.manager = manager;
	}

	public int getBranchid() {
		return branchid;
	}

	public void setBranchid(int branchid) {
		this.branchid = branchid;
	}

	public String getBranchname() {
		return branchname;
	}

	public void setBranchname(String branchname) {
		this.branchname = branchname;
	}

	public String getBranchemail() {
		return branchemail;
	}

	public void setBranchemail(String branchemail) {
		this.branchemail = branchemail;
	}

	public long getBranchphone() {
		return branchphone;
	}

	public void setBranchphone(long branchphone) {
		this.branchphone = branchphone;
	}
}


