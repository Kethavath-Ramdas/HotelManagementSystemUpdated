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
import com.qsp.HotelManagementSystem.service.AddressService;
import com.qsp.HotelManagementSystem.util.ResponseStructure;
import com.qsp.HotelManagementSystem.util.ResponseStructure1;

@RestController
public class AddressControler {
	@Autowired
	AddressService addressService;
	@PostMapping("/saveAddress")
	public ResponseEntity<ResponseStructure<Address>> saveAddress(@RequestBody Address address) {
		return addressService.saveAddress(address);
	}
	@GetMapping("/fetchAddress")
	public ResponseEntity<ResponseStructure<Address>> fetchAddressByid(@RequestParam int addressid) {
		return addressService.fetchAddressByid(addressid);
	}
@DeleteMapping("/deleteAddressByid")
	public ResponseEntity<ResponseStructure<Address>> deleteAddressByid(@RequestParam int addressid) {
		
		return addressService.deleteAddressByid(addressid);
	}
@PutMapping("/updateAddressById")
	public ResponseEntity<ResponseStructure<Address>> updateAddressById(@RequestParam int oldaddressId, @RequestBody Address newaddress) {
		return addressService.updateAddressById(oldaddressId, newaddress);
	}
@GetMapping("/fetchAllAddress")
	public ResponseEntity<ResponseStructure1<Address>> fetchAllAddress() {
		return addressService.fetchAllAddress();
	}
}

