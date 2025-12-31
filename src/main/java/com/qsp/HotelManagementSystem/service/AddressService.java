package com.qsp.HotelManagementSystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.qsp.HotelManagementSystem.dao.Addressdao;
import com.qsp.HotelManagementSystem.dto.Address;
import com.qsp.HotelManagementSystem.exception.AddressNotFound;
import com.qsp.HotelManagementSystem.util.ResponseStructure;
import com.qsp.HotelManagementSystem.util.ResponseStructure1;

@Service
public class AddressService {
	@Autowired
	Addressdao addressdao;
	@Autowired
	ResponseStructure<Address> responseStructure;
	@Autowired
	ResponseStructure1<Address> responseStructure1;

	public ResponseEntity<ResponseStructure<Address>> saveAddress(Address address) {
		responseStructure.setStatusCode(HttpStatus.CREATED.value());
		responseStructure.setMessage("Sucessfully inserted data in Database");
		responseStructure.setData(addressdao.saveAddress(address));
		return new ResponseEntity<ResponseStructure<Address>>(responseStructure, HttpStatus.CREATED);

	}

	public ResponseEntity<ResponseStructure<Address>> fetchAddressByid(int addressid) {
		Address address = addressdao.fetchAddressByid(addressid);
		if (address != null) {
			responseStructure.setStatusCode(HttpStatus.FOUND.value());
			responseStructure.setMessage("Sucessfully Fetcheded data from Database");
			responseStructure.setData(addressdao.fetchAddressByid(addressid));
			return new ResponseEntity<ResponseStructure<Address>>(responseStructure, HttpStatus.FOUND);
		} else {
			throw new AddressNotFound();
		}
	}

	public ResponseEntity<ResponseStructure<Address>> deleteAddressByid(int addressid) {
		Address address = addressdao.fetchAddressByid(addressid);
		if (address != null) {
			responseStructure.setStatusCode(HttpStatus.OK.value());
			responseStructure.setMessage("Sucessfully Deleted data from Database");
			responseStructure.setData(addressdao.deleteAddressByid(addressid));
			return new ResponseEntity<ResponseStructure<Address>>(responseStructure, HttpStatus.OK);
		} else {
			throw new AddressNotFound();
		}
	}

	public ResponseEntity<ResponseStructure<Address>> updateAddressById(int oldaddressId, Address newaddress) {
		Address address = addressdao.fetchAddressByid(oldaddressId);
		if (address != null) {
			responseStructure.setStatusCode(HttpStatus.OK.value());
			responseStructure.setMessage("Sucessfully Deleted data from Database");
			responseStructure.setData(addressdao.updateAddressById(oldaddressId, newaddress));
			return new ResponseEntity<ResponseStructure<Address>>(responseStructure, HttpStatus.OK);
		} else {
			throw new AddressNotFound();
		}
	}

	public ResponseEntity<ResponseStructure1<Address>> fetchAllAddress() {
		responseStructure1.setStatusCode(HttpStatus.FOUND.value());
		responseStructure1.setMessage("Sucessfully FetchededAll data from Database");
		responseStructure1.setData(addressdao.fetchAllAddress());
		return new ResponseEntity<ResponseStructure1<Address>>(responseStructure1, HttpStatus.FOUND);
	}
}
