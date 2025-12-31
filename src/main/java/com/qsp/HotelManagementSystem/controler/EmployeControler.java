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

import com.qsp.HotelManagementSystem.dto.Customer;
import com.qsp.HotelManagementSystem.dto.Employe;
import com.qsp.HotelManagementSystem.service.EmployeService;
import com.qsp.HotelManagementSystem.util.ResponseStructure;
import com.qsp.HotelManagementSystem.util.ResponseStructure1;
@RestController
public class EmployeControler {
	@Autowired
	EmployeService employeService;
	
	@PostMapping("/saveEmploye")
	public ResponseEntity<ResponseStructure<Employe>> saveEmploye(@RequestBody Employe employe)
	{
		return employeService.saveEmploye(employe);
	}
@GetMapping("/fetchByEmployId")
	public ResponseEntity<ResponseStructure<Customer>> fetchByEmployId(@RequestParam int employeid) {
		return employeService.fetchByEmployId(employeid);
	}
@PutMapping("/updateByEmployeId")
	public ResponseEntity<ResponseStructure<Customer>> updateByEmployeId(@RequestParam int oldemployeid,@RequestBody Employe newemploye) {
		return employeService.updateByEmployeId(oldemployeid, newemploye);
	}
@DeleteMapping("/deleteByEmployeId")
	public ResponseEntity<ResponseStructure<Customer>> deleteByEmployeId(@RequestParam int employeid) {
		return employeService.deleteByEmployeId(employeid);
	}
@GetMapping("/fetchAllEmploye")
	public ResponseEntity<ResponseStructure1<Employe>> fetchAllEmploye() {
		return employeService.fetchAllEmploye();
	}
}

