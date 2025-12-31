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
import com.qsp.HotelManagementSystem.dto.Foodorder;
import com.qsp.HotelManagementSystem.service.CustomerService;
import com.qsp.HotelManagementSystem.util.ResponseStructure;
import com.qsp.HotelManagementSystem.util.ResponseStructure1;
@RestController
public class CustomerControler {
	@Autowired
	CustomerService customerService;
	
	@PostMapping("/saveCustomer")
	public ResponseEntity<ResponseStructure<Customer>> saveCustomer(@RequestBody Customer customer) {
		return customerService.saveCustomer(customer);
	}
	@GetMapping("/fetchByCustomerId")
	public ResponseEntity<ResponseStructure<Customer>> fetchByCustomerId(@RequestParam int customerId) {
		return customerService.fetchByCustomerId(customerId);
	}
	@PutMapping("/updateByCustomerId")
	public ResponseEntity<ResponseStructure<Customer>> updateByCustomerId(@RequestParam int oldCustomerid,@RequestBody Customer newCustomer) {
		return customerService.updateByCustomerId(oldCustomerid, newCustomer);
		
	}
	@DeleteMapping("/deleteByCustomerId")
	public ResponseEntity<ResponseStructure<Customer>> deleteByCustomerId(@RequestParam int customerid) {
	return customerService.deleteByCustomerId(customerid);
	}
	@GetMapping("/fetchAllCustomer")
	public ResponseEntity<ResponseStructure1<Customer>> fetchAllCustomer() {
		return customerService.fetchAllCustomer();
	}
	@PutMapping("/addExistingFoodOrderToExistingCustomer")
	public Customer addExistingFoodOrderToExistingCustomer(@RequestParam int foodorderid,@RequestParam int customerId) {
return customerService.addExistingFoodOrderToExistingCustomer(foodorderid, customerId);
	}
	public Customer addnewFoodOrderToExistingCustomer(Foodorder foodorder, int customerId) {
return customerService.addnewFoodOrderToExistingCustomer(foodorder, customerId);
	}
}