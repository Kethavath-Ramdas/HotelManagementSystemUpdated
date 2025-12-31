package com.qsp.HotelManagementSystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.qsp.HotelManagementSystem.dao.Customerdao;
import com.qsp.HotelManagementSystem.dto.Customer;
import com.qsp.HotelManagementSystem.dto.Foodorder;
import com.qsp.HotelManagementSystem.exception.CustomerNotFound;
import com.qsp.HotelManagementSystem.util.ResponseStructure;
import com.qsp.HotelManagementSystem.util.ResponseStructure1;

@Service
public class CustomerService {
	@Autowired 
	Customerdao customerdao;
	@Autowired
	ResponseStructure<Customer> responseStructure;
	@Autowired
	ResponseStructure1<Customer> responseStructure1;
	
	public ResponseEntity< ResponseStructure<Customer>> saveCustomer(Customer customer) {
		
		responseStructure.setStatusCode(HttpStatus.CREATED.value());
		responseStructure.setMessage("Sucessfully inserted data in Database");
		responseStructure.setData(customerdao.saveCustomer(customer));
		return new ResponseEntity<ResponseStructure<Customer>>(responseStructure, HttpStatus.CREATED);
	}
	
	public ResponseEntity< ResponseStructure<Customer>> fetchByCustomerId(int customerId) {
	Customer customer	=customerdao.fetchByCustomerId(customerId);
	if(customer!=null) {
		responseStructure.setStatusCode(HttpStatus.FOUND.value());
		responseStructure.setMessage("Sucessfully inserted data in Database");
		responseStructure.setData(customerdao.fetchByCustomerId(customerId));
		return new ResponseEntity<ResponseStructure<Customer>>(responseStructure, HttpStatus.FOUND);
		}
	else {
		throw new CustomerNotFound();
	}
	}
	public ResponseEntity< ResponseStructure<Customer>> updateByCustomerId(int oldCustomerid,Customer newCustomer) {
		Customer customer	=customerdao.fetchByCustomerId(oldCustomerid);
		if(customer!=null) {
		responseStructure.setStatusCode(HttpStatus.OK.value());
		responseStructure.setMessage("Sucessfully Fetcheded data from Database");
		responseStructure.setData(customerdao.updateByCustomerId(oldCustomerid, newCustomer));
		return new ResponseEntity<ResponseStructure<Customer>>(responseStructure, HttpStatus.OK);
		}
		else {
			throw new CustomerNotFound();
	}}
	public ResponseEntity<ResponseStructure<Customer> >deleteByCustomerId(int customerid) {
		Customer customer	=customerdao.fetchByCustomerId(customerid);
		if(customer!=null) {
		responseStructure.setStatusCode(HttpStatus.OK.value());
		responseStructure.setMessage("Sucessfully Deleted data from Database");
		responseStructure.setData( customerdao.deleteByCustomerId(customerid));
		return new ResponseEntity<ResponseStructure<Customer>>(responseStructure, HttpStatus.OK);
		}
		else {
			throw new CustomerNotFound();
		}}
	public ResponseEntity< ResponseStructure1<Customer> >fetchAllCustomer() {
		responseStructure1.setStatusCode(HttpStatus.FOUND.value());
		responseStructure1.setMessage("Sucessfully FetchededAll data from Database");
		responseStructure1.setData(customerdao.fetchAllCustomer());
		return new ResponseEntity<ResponseStructure1<Customer>>(responseStructure1, HttpStatus.FOUND);
	
	}
	public Customer addExistingFoodOrderToExistingCustomer(int foodorderid, int customerId) {
		return customerdao.addExistingFoodOrderToExistingCustomer(foodorderid, customerId);
	}
	public Customer addnewFoodOrderToExistingCustomer(Foodorder foodorder, int customerId) {
return customerdao.addnewFoodOrderToExistingCustomer(foodorder, customerId);
	}
}
