package com.qsp.HotelManagementSystem.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.qsp.HotelManagementSystem.dto.Address;
import com.qsp.HotelManagementSystem.repo.Addressrepo;

@Repository
public class Addressdao {
	@Autowired
	Addressrepo addressrepo;

	public Address saveAddress(Address address) {
		return addressrepo.save(address);
	}

	public Address fetchAddressByid(int addressid) {
		Optional<Address> address= addressrepo.findById(addressid);
		if(address.isPresent()) {
			return address.get();
		}
		return null;
	}

	public Address deleteAddressByid(int addressid) {
		Address address = addressrepo.findById(addressid).get();
		addressrepo.delete(address);
		return address;
	}

	public Address updateAddressById(int oldaddressId, Address newaddress) {
		newaddress.setAddressid(oldaddressId);
		return addressrepo.save(newaddress);
	}

	public List<Address> fetchAllAddress() {
		return addressrepo.findAll();
	}
}
