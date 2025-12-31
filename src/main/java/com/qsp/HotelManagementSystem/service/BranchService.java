package com.qsp.HotelManagementSystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.qsp.HotelManagementSystem.dao.Branchdao;
import com.qsp.HotelManagementSystem.dto.Address;
import com.qsp.HotelManagementSystem.dto.Branch;
import com.qsp.HotelManagementSystem.dto.Customer;
import com.qsp.HotelManagementSystem.dto.Employe;
import com.qsp.HotelManagementSystem.dto.Manager;
import com.qsp.HotelManagementSystem.dto.Menu;
import com.qsp.HotelManagementSystem.exception.BranchNotFound;
import com.qsp.HotelManagementSystem.util.ResponseStructure;
import com.qsp.HotelManagementSystem.util.ResponseStructure1;

@Service
public class BranchService {
	@Autowired
	Branchdao branchdao;
	@Autowired
	ResponseStructure<Branch> responseStructure;
	@Autowired
	ResponseStructure1<Branch> responseStructure1;
	public ResponseEntity<ResponseStructure<Branch> >saveBranch(Branch branch) {
		responseStructure.setStatusCode(HttpStatus.CREATED.value());
		responseStructure.setMessage("Sucessfully inserted data in Database");
		responseStructure.setData(branchdao.saveBranch(branch));
		return new ResponseEntity<ResponseStructure<Branch>>(responseStructure, HttpStatus.CREATED);
	}
	public ResponseEntity<ResponseStructure<Branch> >fetchByBranchId(int branchid) {
Branch branch=branchdao.fetchByBranchId(branchid);
if(branch!=null) {
		responseStructure.setStatusCode(HttpStatus.FOUND.value());
		responseStructure.setMessage("Sucessfully Fetcheded data from Database");
		responseStructure.setData(branchdao.fetchByBranchId(branchid));
		return new ResponseEntity<ResponseStructure<Branch>>(responseStructure, HttpStatus.FOUND);
}
else {
	throw new BranchNotFound();
}
	}

	public ResponseEntity< ResponseStructure<Branch>> deleteByBranchId(int branchid) {
		Branch branch=branchdao.fetchByBranchId(branchid);
		if(branch!=null) {
		responseStructure.setStatusCode(HttpStatus.OK.value());
		responseStructure.setMessage("Sucessfully Deleted data from Database");
		responseStructure.setData(branchdao.deleteByBranchId(branchid));
		return new ResponseEntity<ResponseStructure<Branch>>(responseStructure, HttpStatus.OK);
	}else {
		throw new BranchNotFound();
	}}

	public ResponseEntity< ResponseStructure<Branch> >updateByBranchId(int oldBranchId, Branch newBranch) {
		Branch branch=branchdao.fetchByBranchId(oldBranchId);
		if(branch!=null) {
		responseStructure.setStatusCode(HttpStatus.OK.value());
		responseStructure.setMessage("Sucessfully Deleted data from Database");
		responseStructure.setData(branchdao.updateByBranchId(oldBranchId, newBranch));
		return new ResponseEntity<ResponseStructure<Branch>>(responseStructure, HttpStatus.OK);
	}
		else {
			throw new BranchNotFound();
		}}

	public ResponseEntity< ResponseStructure1<Branch>> fetchAllBranch() {
		responseStructure1.setStatusCode(HttpStatus.FOUND.value());
		responseStructure1.setMessage("Sucessfully FetchededAll data from Database");
		responseStructure1.setData( branchdao.fetchAllBranch());
		return new ResponseEntity<ResponseStructure1<Branch>>(responseStructure1,HttpStatus.FOUND );
	}
	public Branch addExistingManagerToExistingBranch(int managerid,int branchid ) {
		return branchdao.addExistingManagerToExistingBranch(managerid, branchid);
				}
	
	public Branch addnewManagerToExistingBranch(Manager manager,int branchid) {
		return branchdao.addnewManagerToExistingBranch(manager, branchid);	
	}
	public Branch addExistingAddressToExistingBranch(int addressid, int branchid) {
		return branchdao.addExistingAddressToExistingBranch(addressid, branchid);
	}
	public Branch addnewAddressToExistingBranch(Address address, int branchid) {
return branchdao.addnewAddressToExistingBranch(address, branchid);

}
	public Branch addExistingMenuToExistingBranch(int menuid, int branchid) {
return branchdao.addExistingAddressToExistingBranch(menuid, branchid);
}
	public Branch addnewMenuToExistingBranch(Menu menu, int branchid) {
		return branchdao.addnewMenuToExistingBranch(menu, branchid);
	}
	public Branch addExistingCustomerToExistingBranch(int customerid, int branchid) {
return branchdao.addExistingCustomerToExistingBranch(customerid, branchid);
}
	public Branch addnewCustomerToExistingBranch(Customer customer, int branchid) {
		return branchdao.addnewCustomerToExistingBranch(customer, branchid);
	}
	public Branch addExistingEmployeToExistingBranch(int employeid, int branchid) {
return branchdao.addExistingEmployeToExistingBranch(employeid, branchid);
}
	public Branch addnewEmployeToExistingBranch(Employe employe, int branchid) {
return branchdao.addnewEmployeToExistingBranch(employe, branchid);
	}
}

