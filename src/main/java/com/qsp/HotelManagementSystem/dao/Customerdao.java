package com.qsp.HotelManagementSystem.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.qsp.HotelManagementSystem.dto.Customer;
import com.qsp.HotelManagementSystem.dto.Foodorder;
import com.qsp.HotelManagementSystem.repo.Customerrepo;

@Repository
public class Customerdao {
@Autowired
Customerrepo customerrepo;
@Autowired
Foodorderdao foodorderdao;

public Customer saveCustomer(Customer customer) {
	return customerrepo.save(customer);
}
public Customer fetchByCustomerId(int customerId) {
Optional<Customer>customer= customerrepo.findById(customerId);
if(customer.isPresent()) {
	return customer.get();
}
return null;
}
public Customer updateByCustomerId(int oldCustomerid,Customer newCustomer) {
	newCustomer.setCustomerid(oldCustomerid);
	customerrepo.save(newCustomer);
	return newCustomer;
	
}
public Customer deleteByCustomerId(int customerid) {
	Customer customer= customerrepo.findById(customerid).get();
	customerrepo.delete(customer);
return customer;
}
public List<Customer> fetchAllCustomer() {
	return customerrepo.findAll();
}
public Customer addExistingFoodOrderToExistingCustomer(int foodorderid, int customerId) {
	Customer customer=fetchByCustomerId(customerId);
	Foodorder foodorder=foodorderdao.fetchByFoodOrderId(foodorderid);
	List<Foodorder> list = customer.getFoodorder();
	list.add(foodorder);
	customer.setFoodorder(list);
	return saveCustomer(customer);
}
public Customer addnewFoodOrderToExistingCustomer(Foodorder foodorder, int customerId) {
	Customer customer=fetchByCustomerId(customerId);
	List<Foodorder> list = customer.getFoodorder();
	list.add(foodorder);
	customer.setFoodorder(list);
	return saveCustomer(customer);
}


}