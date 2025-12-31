package com.qsp.HotelManagementSystem.exception;

public class FoodOrderNotFound extends RuntimeException{
	private String message="PLEASE ENTRE VALID DATA";
	public String getMessage() {
		return message;
	}

}
