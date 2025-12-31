package com.qsp.HotelManagementSystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.qsp.HotelManagementSystem.dao.Fooddao;
import com.qsp.HotelManagementSystem.dto.Food;
import com.qsp.HotelManagementSystem.dto.Foodorder;
import com.qsp.HotelManagementSystem.exception.FoodNotFound;
import com.qsp.HotelManagementSystem.util.ResponseStructure;
import com.qsp.HotelManagementSystem.util.ResponseStructure1;

@Service
public class FoodService {
	@Autowired
	Fooddao fooddao;
	@Autowired
	ResponseStructure<Food> responseStructure;
	@Autowired
	ResponseStructure1<Food> responseStructure1;

	public ResponseEntity< ResponseStructure<Food>> saveFood(Food food) {
		responseStructure.setStatusCode(HttpStatus.CREATED.value());
		responseStructure.setMessage("Sucessfully inserted data in Database");
		responseStructure.setData(fooddao.saveFood(food));
		return new ResponseEntity<ResponseStructure<Food>>(responseStructure, HttpStatus.CREATED) ;
	}

	public ResponseEntity< ResponseStructure<Food>> fetchByFoodId(int foodId) {
		Food food=fooddao.fetchByFoodId(foodId);
		if(food!=null) {
		responseStructure.setStatusCode(HttpStatus.FOUND.value());
		responseStructure.setMessage("Sucessfully inserted data in Database");
		responseStructure.setData(fooddao.fetchByFoodId(foodId));
		return new ResponseEntity<ResponseStructure<Food>>(responseStructure, HttpStatus.FOUND) ;
	}
		else {
			throw new FoodNotFound();
		}
	}

	public ResponseEntity<ResponseStructure<Food>> updateByFoodId(int oldfoodid, Food newfood) {
		Food food=fooddao.fetchByFoodId(oldfoodid);
		if(food!=null) {
		responseStructure.setStatusCode(HttpStatus.OK.value());
		responseStructure.setMessage("Sucessfully updated data in Database");
		responseStructure.setData(fooddao.updateByFoodId(oldfoodid, newfood));
		return new ResponseEntity<ResponseStructure<Food>>(responseStructure, HttpStatus.OK) ;
	}else {
		throw new FoodNotFound();
	}
}

	public ResponseEntity<ResponseStructure<Food>> deleteByFoodId(int foodId) {
		Food food=fooddao.fetchByFoodId(foodId);
		if(food!=null) {
		responseStructure.setStatusCode(HttpStatus.OK.value());
		responseStructure.setMessage("Sucessfully inserted data in Database");
		responseStructure.setData(fooddao.deleteByFoodId(foodId));
		return new ResponseEntity<ResponseStructure<Food>>(responseStructure, HttpStatus.OK);

	}else {
		throw new FoodNotFound();
	}
}

	public ResponseEntity< ResponseStructure1<Food>> fetchAllFood() {
		responseStructure1.setStatusCode(HttpStatus.FOUND.value());
		responseStructure1.setMessage("Sucessfully FetchededAll data from Database");
		responseStructure1.setData(fooddao.fetchAllFood());
		return new ResponseEntity<ResponseStructure1<Food>>(responseStructure1, HttpStatus.FOUND);
	
	}
	public Food addExisitingFoodorderToExistingFood(int foodorderId,int foodId) {
return fooddao.addExisitingFoodorderToExistingFood(foodorderId, foodId);
}
	public Food addNEwFoodorderToExistingFood(Foodorder newfoodorder,int foodId) {
		return fooddao.addNEwFoodorderToExistingFood(newfoodorder, foodId);
	}}

	
