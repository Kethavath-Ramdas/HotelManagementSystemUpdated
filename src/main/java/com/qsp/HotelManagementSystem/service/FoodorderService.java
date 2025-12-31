package com.qsp.HotelManagementSystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.qsp.HotelManagementSystem.dao.Foodorderdao;
import com.qsp.HotelManagementSystem.dto.Foodorder;
import com.qsp.HotelManagementSystem.dto.Payment;
import com.qsp.HotelManagementSystem.exception.FoodNotFound;
import com.qsp.HotelManagementSystem.util.ResponseStructure;
import com.qsp.HotelManagementSystem.util.ResponseStructure1;

@Service
public class FoodorderService {
	@Autowired
	Foodorderdao foodorderdao;
@Autowired
ResponseStructure<Foodorder> responseStructure;
@Autowired
ResponseStructure1<Foodorder> responseStructure1;

	public ResponseEntity< ResponseStructure<Foodorder>> saveFoodorder(Foodorder foodorder) {
		responseStructure.setStatusCode(HttpStatus.CREATED.value());
		responseStructure.setMessage("Sucessfully inserted data in Database");
		responseStructure.setData(foodorderdao.saveFoodOrder(foodorder));
		return new ResponseEntity<ResponseStructure<Foodorder>>(responseStructure, HttpStatus.CREATED);
	}

	public ResponseEntity<ResponseStructure<Foodorder>> fetchByFoodOrderId(int foodOrderId) {
		Foodorder foodorder=foodorderdao.fetchByFoodOrderId(foodOrderId);
		if(foodorder!=null) {
		responseStructure.setStatusCode(HttpStatus.FOUND.value());
		responseStructure.setMessage("Sucessfully inserted data in Database");
		responseStructure.setData(foodorderdao.fetchByFoodOrderId(foodOrderId));
		return new ResponseEntity<ResponseStructure<Foodorder>>(responseStructure, HttpStatus.FOUND);
	}
		else {
			throw new FoodNotFound();
		}
		}

	public ResponseEntity<ResponseStructure<Foodorder>> updateByFoodOrderId(int oldfoodOrderId, Foodorder newfoodorder) {
		Foodorder foodorder=foodorderdao.fetchByFoodOrderId(oldfoodOrderId);
		if(foodorder!=null) {
		responseStructure.setStatusCode(HttpStatus.OK.value());
		responseStructure.setMessage("Sucessfully inserted data in Database");
		responseStructure.setData(foodorderdao.updateByFoodOrderId(oldfoodOrderId, newfoodorder));
		return new ResponseEntity<ResponseStructure<Foodorder>>(responseStructure, HttpStatus.OK);
	}else {
		throw new FoodNotFound();
	}}

	public ResponseEntity<ResponseStructure<Foodorder>> deleteByFoodOrderId(int foodOrderId) {
		Foodorder foodorder=foodorderdao.fetchByFoodOrderId(foodOrderId);
		if(foodorder!=null) {
		responseStructure.setStatusCode(HttpStatus.OK.value());
		responseStructure.setMessage("Sucessfully inserted data in Database");
		responseStructure.setData(foodorderdao.deleteByFoodOrderId(foodOrderId));
		return new ResponseEntity<ResponseStructure<Foodorder>>(responseStructure, HttpStatus.OK);
	}else {
		throw new FoodNotFound();
	}}

	public ResponseEntity< ResponseStructure1<Foodorder>> fetchByAllFoodorder() {
		responseStructure1.setStatusCode(HttpStatus.FOUND.value());
		responseStructure1.setMessage("Sucessfully FetchededAll data from Database");
		responseStructure1.setData(foodorderdao.fetchByAllFoodorder());
		return new ResponseEntity<ResponseStructure1<Foodorder>>(responseStructure1, HttpStatus.FOUND);
	}
	public Foodorder AddexsistingPaymentTOExsistingFoodorder(int paymentid,int foodorderid ) {
		return AddexsistingPaymentTOExsistingFoodorder(paymentid, foodorderid);
	}
	public Foodorder AddNewPaymentTOExsistingFoodorder(Payment payment,int foodorderid ) {
		return AddNewPaymentTOExsistingFoodorder(payment, foodorderid);
	}

}