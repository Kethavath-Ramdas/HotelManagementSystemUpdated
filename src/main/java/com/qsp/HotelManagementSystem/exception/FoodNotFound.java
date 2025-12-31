package com.qsp.HotelManagementSystem.exception;

public class FoodNotFound extends RuntimeException {
	private String message="PLEASE ENTRE VALID DATA";
	public String getMessage() {
		return message;
	}

}
