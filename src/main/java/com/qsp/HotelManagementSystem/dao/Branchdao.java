package com.qsp.HotelManagementSystem.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.qsp.HotelManagementSystem.dto.Address;
import com.qsp.HotelManagementSystem.dto.Branch;
import com.qsp.HotelManagementSystem.dto.Customer;
import com.qsp.HotelManagementSystem.dto.Employe;
import com.qsp.HotelManagementSystem.dto.Manager;
import com.qsp.HotelManagementSystem.dto.Menu;
import com.qsp.HotelManagementSystem.repo.Branchrepo;

@Repository
public class Branchdao {
	@Autowired
	Branchrepo branchrepo;

	@Autowired
	Managerdao managerdao;

	@Autowired
	Addressdao addressdao;

	@Autowired
	Menudao menudao;
	@Autowired
	Customerdao customerdao;
	@Autowired
	Employedao employedao;

	public Branch saveBranch(Branch branch) {
		return branchrepo.save(branch);
	}

	public Branch fetchByBranchId(int branchid) {
		Optional<Branch> branch= branchrepo.findById(branchid);
		if(branch.isPresent()) {
			return branch.get();
		}
		return null;
	}

	public Branch deleteByBranchId(int branchid) {
		Branch branch = branchrepo.findById(branchid).get();
		branchrepo.delete(branch);
		return branch;
	}

	public Branch updateByBranchId(int oldBranchId, Branch newBranch) {
		newBranch.setBranchid(oldBranchId);
		return branchrepo.save(newBranch);

	}

	public List<Branch> fetchAllBranch() {
		return branchrepo.findAll();
	}

	public Branch addExistingManagerToExistingBranch(int managerid, int branchid) {
		Branch branch = fetchByBranchId(branchid);
		Manager manager = managerdao.fetchByManagerId(managerid);
		branch.setManager(manager);
		return saveBranch(branch);
	}

	public Branch addnewManagerToExistingBranch(Manager manager, int branchid) {
		Branch branch = fetchByBranchId(branchid);
		branch.setManager(manager);
		return saveBranch(branch);
	}

	public Branch addExistingAddressToExistingBranch(int addressid, int branchid) {
		Branch branch = fetchByBranchId(branchid);
		Address address = addressdao.fetchAddressByid(addressid);
		branch.setAddress(address);
		return saveBranch(branch);
	}

	public Branch addnewAddressToExistingBranch(Address address, int branchid) {
		Branch branch = fetchByBranchId(branchid);
		branch.setAddress(address);
		return saveBranch(branch);
	}

	public Branch addExistingMenuToExistingBranch(int menuid, int branchid) {
		Branch branch = fetchByBranchId(branchid);
		Menu menu = menudao.fetchByMenuId(menuid);
		branch.setMenu(menu);
		return saveBranch(branch);
	}

	public Branch addnewMenuToExistingBranch(Menu menu, int branchid) {
		Branch branch = fetchByBranchId(branchid);
		branch.setMenu(menu);
		return saveBranch(branch);
	}

	public Branch addExistingCustomerToExistingBranch(int customerid, int branchid) {
		Branch branch = fetchByBranchId(branchid);
		Customer customer = customerdao.fetchByCustomerId(customerid);
		List<Customer> list = branch.getCustomer();
		list.add(customer);
		branch.setCustomer(list);
		return saveBranch(branch);

	}

	public Branch addnewCustomerToExistingBranch(Customer customer, int branchid) {
		Branch branch = fetchByBranchId(branchid);
		List<Customer> list = branch.getCustomer();
		list.add(customer);
		branch.setCustomer(list);
		return saveBranch(branch);

	}

	public Branch addExistingEmployeToExistingBranch(int employeid, int branchid) {
		Branch branch = fetchByBranchId(branchid);
		Employe employe = employedao.fetchByEmployId(employeid);
		List<Employe> list = branch.getEmploye();
		list.add(employe);
		branch.setEmploye(list);
		return saveBranch(branch);
	}
	public Branch addnewEmployeToExistingBranch(Employe employe, int branchid) {
		Branch branch = fetchByBranchId(branchid);
		List<Employe> list = branch.getEmploye();
		list.add(employe);
		branch.setEmploye(list);
		return saveBranch(branch);
	}

}
