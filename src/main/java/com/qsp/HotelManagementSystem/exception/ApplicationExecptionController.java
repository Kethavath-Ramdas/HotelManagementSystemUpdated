package com.qsp.HotelManagementSystem.exception;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.qsp.HotelManagementSystem.dto.Resturant;
import com.qsp.HotelManagementSystem.util.ResponseStructure;

@RestControllerAdvice

public class ApplicationExecptionController  {
	@Autowired
	ResponseStructure responseStructure;
	
	@ExceptionHandler(AddressNotFound.class)
	public ResponseEntity<ResponseStructure<String>> addressNotFound(AddressNotFound addressNotFound) {
		responseStructure.setStatusCode(HttpStatus.NOT_FOUND.value());
		responseStructure.setMessage("Id not found plese enter valid Id");
		responseStructure.setData(addressNotFound.getMessage());
		return new ResponseEntity<ResponseStructure<String>>(responseStructure, HttpStatus.NOT_FOUND);
	}
	@ExceptionHandler(BranchNotFound.class)
	public ResponseEntity<ResponseStructure<String>> BranchNotFound(BranchNotFound branchNotFound) {
		responseStructure.setStatusCode(HttpStatus.NOT_FOUND.value());
		responseStructure.setMessage("Id not found plese enter valid Id");
		responseStructure.setData(branchNotFound.getMessage());
		return new ResponseEntity<ResponseStructure<String>>(responseStructure, HttpStatus.NOT_FOUND);
	
}
	@ExceptionHandler(CustomerNotFound.class)
	public ResponseEntity<ResponseStructure<String>> CustomerNotFound(CustomerNotFound customerNotFound) {
		responseStructure.setStatusCode(HttpStatus.NOT_FOUND.value());
		responseStructure.setMessage("Id not found plese enter valid Id");
		responseStructure.setData(customerNotFound.getMessage());
		return new ResponseEntity<ResponseStructure<String>>(responseStructure, HttpStatus.NOT_FOUND);
	}
	@ExceptionHandler(EmployeNotFound.class)
	public ResponseEntity<ResponseStructure<String>> EmployeNotFound(EmployeNotFound employeNotFound) {
		responseStructure.setStatusCode(HttpStatus.NOT_FOUND.value());
		responseStructure.setMessage("Id not found plese enter valid Id");
		responseStructure.setData(employeNotFound.getMessage());
		return new ResponseEntity<ResponseStructure<String>>(responseStructure, HttpStatus.NOT_FOUND);
}
	@ExceptionHandler(FoodNotFound.class)
	public ResponseEntity<ResponseStructure<String>> FoodNotFound(FoodNotFound foodNotFound) {
		responseStructure.setStatusCode(HttpStatus.NOT_FOUND.value());
		responseStructure.setMessage("Id not found plese enter valid Id");
		responseStructure.setData(foodNotFound.getMessage());
		return new ResponseEntity<ResponseStructure<String>>(responseStructure, HttpStatus.NOT_FOUND);
	}
	@ExceptionHandler(FoodOrderNotFound.class)
	public ResponseEntity<ResponseStructure<String>> FoodOrderNotFound(FoodOrderNotFound foodOrderdNotFound) {
		responseStructure.setStatusCode(HttpStatus.NOT_FOUND.value());
		responseStructure.setMessage("Id not found plese enter valid Id");
		responseStructure.setData(foodOrderdNotFound.getMessage());
		return new ResponseEntity<ResponseStructure<String>>(responseStructure, HttpStatus.NOT_FOUND);
		
	}
	@ExceptionHandler(ManagerNotFound.class)
	public ResponseEntity<ResponseStructure<String>> ManagerNotFound(ManagerNotFound mangerNotFound) {
		responseStructure.setStatusCode(HttpStatus.NOT_FOUND.value());
		responseStructure.setMessage("Id not found plese enter valid Id");
		responseStructure.setData(mangerNotFound.getMessage());
		return new ResponseEntity<ResponseStructure<String>>(responseStructure, HttpStatus.NOT_FOUND);
	}
	@ExceptionHandler(MenuNotFound.class)
	public ResponseEntity<ResponseStructure<String>> MenuNotFound(MenuNotFound menuNotFound) {
		responseStructure.setStatusCode(HttpStatus.NOT_FOUND.value());
		responseStructure.setMessage("Id not found plese enter valid Id");
		responseStructure.setData(menuNotFound.getMessage());
		return new ResponseEntity<ResponseStructure<String>>(responseStructure, HttpStatus.NOT_FOUND);
	}
	@ExceptionHandler(OwnerNotFound.class)
	public ResponseEntity<ResponseStructure<String>> OwnerNotFound(OwnerNotFound ownerNotFound) {
		responseStructure.setStatusCode(HttpStatus.NOT_FOUND.value());
		responseStructure.setMessage("Id not found plese enter valid Id");
		responseStructure.setData(ownerNotFound.getMessage());
		return new ResponseEntity<ResponseStructure<String>>(responseStructure, HttpStatus.NOT_FOUND);
	}
	@ExceptionHandler(PaymentNotFound.class)
	public ResponseEntity<ResponseStructure<String>> PaymentNotFound(PaymentNotFound paymentNotFound) {
		responseStructure.setStatusCode(HttpStatus.NOT_FOUND.value());
		responseStructure.setMessage("Id not found plese enter valid Id");
		responseStructure.setData(paymentNotFound.getMessage());
		return new ResponseEntity<ResponseStructure<String>>(responseStructure, HttpStatus.NOT_FOUND);
	}
	@ExceptionHandler(ResturantNotFound.class)
	public ResponseEntity<ResponseStructure<String>> ResturantNotFound(ResturantNotFound resturantNotFound) {
		responseStructure.setStatusCode(HttpStatus.NOT_FOUND.value());
		responseStructure.setMessage("Id not found plese enter valid Id");
		responseStructure.setData(resturantNotFound.getMessage());
		return new ResponseEntity<ResponseStructure<String>>(responseStructure, HttpStatus.NOT_FOUND);
	}
}
		
		
		

		
		
		
		
		