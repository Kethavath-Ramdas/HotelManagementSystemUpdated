package com.qsp.HotelManagementSystem.exception;

public class CustomerNotFound extends RuntimeException{
	private String message="PLEASE ENTRE VALID DATA";
	public String getMessage() {
		return message;
	}

}
