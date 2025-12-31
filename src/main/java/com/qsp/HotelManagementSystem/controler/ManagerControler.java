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
import com.qsp.HotelManagementSystem.dto.Manager;
import com.qsp.HotelManagementSystem.service.ManagerService;
import com.qsp.HotelManagementSystem.util.ResponseStructure;
import com.qsp.HotelManagementSystem.util.ResponseStructure1;

@RestController
public class ManagerControler {
	@Autowired
	ManagerService managerService;
@PostMapping("/saveManager")
	public ResponseEntity<ResponseStructure<Manager>> saveManager(@RequestBody Manager manager) {
		return managerService.saveManager(manager);
	}
@GetMapping("/fetchByManagerId")
	public ResponseEntity<ResponseStructure<Manager>> fetchByManagerId(@RequestParam int managerid) {
		return managerService.fetchByManagerId(managerid);
	}
@PutMapping("/updateByManagerid")
	public ResponseEntity<ResponseStructure<Manager>> updateByManagerid(@RequestParam int oldmanagerid,@RequestBody Manager newmanager) {
		return managerService.updateByManagerid(oldmanagerid, newmanager);
	}
@DeleteMapping("/deleteByManagerId")
	public ResponseEntity<ResponseStructure<Manager>> deleteByManagerId(@RequestParam int managerId) {
		return managerService.deleteByManagerId(managerId);
	}
@GetMapping("/fetchAllManager")
	public ResponseStructure1<Manager> fetchAllManager() {
		return managerService.fetchAllManager();
	}
}
