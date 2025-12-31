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

import com.qsp.HotelManagementSystem.dto.Branch;
import com.qsp.HotelManagementSystem.dto.Resturant;
import com.qsp.HotelManagementSystem.service.ResturantService;
import com.qsp.HotelManagementSystem.util.ResponseStructure;
import com.qsp.HotelManagementSystem.util.ResponseStructure1;

@RestController
public class ResturantControler {
	@Autowired
	ResturantService resturantService;

	@PostMapping("/saveResturant")
	public ResponseEntity<ResponseStructure<Resturant>> saveResturant(@RequestBody Resturant resturant) {
		return resturantService.saveResturant(resturant);
	}

	@GetMapping("/fetchByResturantId")
	public ResponseEntity<ResponseStructure<Resturant>> fetchByResturantId(@RequestParam int resturantid) {
		return resturantService.fetchByResturantId(resturantid);
	}

	@PutMapping("/updateByResturantId")
	public ResponseEntity<ResponseStructure<Resturant>> updateByResturantId(@RequestParam int oldresturantid, @RequestBody Resturant newresturant) {
		return resturantService.updateByResturantId(oldresturantid, newresturant);
	}

	@DeleteMapping("/deleteByResturantId")
	public ResponseStructure<Resturant> deleteByResturantId(@RequestParam int resturantid) {
		return resturantService.deleteByResturantId(resturantid);
	}

	@GetMapping("/fetchByAllResturantId")
	public ResponseEntity<ResponseStructure1<Resturant>> fetchByAllResturantId() {
		return resturantService.fetchByAllResturantId();
	}
	@PutMapping("/addExistingBranchToExistingResturant")
	public Resturant addExistingBranchToExistingResturant(@RequestParam int branchid,@RequestParam int resturantid) {
		return resturantService.addExistingBranchToExistingResturant(branchid, resturantid);
	}
	@PutMapping("/addNewBranchToExistingResturant")
	public Resturant addNewBranchToExistingResturant(@RequestBody Branch branch,@RequestParam int resturantid) {
		return resturantService.addNewBranchToExistingResturant(branch, resturantid);
}}
