package com.qsp.HotelManagementSystem.controler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.qsp.HotelManagementSystem.dto.Address;
import com.qsp.HotelManagementSystem.dto.Branch;
import com.qsp.HotelManagementSystem.dto.Customer;
import com.qsp.HotelManagementSystem.dto.Employe;
import com.qsp.HotelManagementSystem.dto.Manager;
import com.qsp.HotelManagementSystem.dto.Menu;
import com.qsp.HotelManagementSystem.service.BranchService;
import com.qsp.HotelManagementSystem.util.ResponseStructure;
import com.qsp.HotelManagementSystem.util.ResponseStructure1;

@RestController
public class BranchControler {
	@Autowired
	BranchService branchService;

	@PostMapping("/saveBranch")
	public ResponseEntity<ResponseStructure<Branch>> saveBranch(@RequestBody Branch branch) {
		return branchService.saveBranch(branch);
	}

	@GetMapping("/fetchByBranchId")
	public ResponseEntity<ResponseStructure<Branch>> fetchByBranchId(@RequestParam int branchid) {
		return branchService.fetchByBranchId(branchid);
	}

	@PutMapping("/updateByBranchId")
	public ResponseEntity<ResponseStructure<Branch>> updateByBranchId(@RequestParam int oldBranchId, @RequestBody Branch newBranch) {
		return branchService.updateByBranchId(oldBranchId, newBranch);
	}

	@GetMapping("/fetchAllBranch")
	public ResponseEntity<ResponseStructure1<Branch>> fetchAllBranch() {
		return branchService.fetchAllBranch();
	}

	@DeleteMapping("/deleteByBranchId")
	public ResponseEntity<ResponseStructure<Branch>> deleteByBranchId(int branchid) {
		return branchService.deleteByBranchId(branchid);
	}

	@PutMapping("/addExistingManagerToExistingBranch")
	public Branch addExistingManagerToExistingBranch(@RequestParam int managerid, @RequestParam int branchid) {
		return branchService.addExistingManagerToExistingBranch(managerid, branchid);
	}

	@PutMapping("/addnewManagerToExistingBranch")
	public Branch addnewManagerToExistingBranch(@RequestBody Manager manager, @RequestParam int branchid) {
		return branchService.addnewManagerToExistingBranch(manager, branchid);
	}
	@PutMapping("/addExistingAddressToExistingBranch")
	public Branch addExistingAddressToExistingBranch(@RequestParam int addressid,@RequestParam int branchid) {
		return branchService.addExistingAddressToExistingBranch(addressid, branchid);
	}
@PutMapping("/addnewAddressToExistingBranch")
	public Branch addnewAddressToExistingBranch(@RequestBody Address address,@RequestParam int branchid) {
		return branchService.addnewAddressToExistingBranch(address, branchid);
	}
@PutMapping("/addExistingMenuToExistingBranch")
public Branch addExistingMenuToExistingBranch(@RequestParam int menuid,@RequestParam int branchid) {
return branchService.addExistingMenuToExistingBranch(menuid, branchid);
}
@PutMapping("/addnewMenuToExistingBranch")
public Branch addnewMenuToExistingBranch(@RequestBody Menu menu,@RequestParam int branchid) {
	return branchService.addnewMenuToExistingBranch(menu, branchid);
}
@PutMapping("/addExistingCustomerToExistingBranch")
public Branch addExistingCustomerToExistingBranch(@RequestParam int customerid,@RequestParam int branchid) {
return branchService.addExistingCustomerToExistingBranch(customerid, branchid);
}
@PutMapping("/addnewCustomerToExistingBranch")
public Branch addnewCustomerToExistingBranch(@RequestBody Customer customer,@RequestParam int branchid) {
return branchService.addnewCustomerToExistingBranch(customer, branchid);
}
@PutMapping("/addExistingEmployeToExistingBranch")
public Branch addExistingEmployeToExistingBranch(@RequestParam int employeid,@RequestParam int branchid) {
	return branchService.addExistingEmployeToExistingBranch(employeid, branchid);
}
public Branch addnewEmployeToExistingBranch(@RequestBody Employe employe,@RequestParam int branchid) {
return branchService.addnewEmployeToExistingBranch(employe, branchid);
}
}