package com.qsp.HotelManagementSystem.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.qsp.HotelManagementSystem.dto.Food;
import com.qsp.HotelManagementSystem.dto.Foodorder;
import com.qsp.HotelManagementSystem.repo.Foodrepo;

@Repository
public class Fooddao {
	@Autowired
	Foodrepo foodrepo;
	@Autowired
	Foodorderdao foodorderdao;

	public Food saveFood(Food food) {
		return foodrepo.save(food);
	}

	public Food fetchByFoodId(int foodId) {
		Optional<Food>food= foodrepo.findById(foodId);
		if(food.isPresent()) {
			return food.get();
		}
		return null;
		
	}

	public Food updateByFoodId(int oldfoodid, Food newfood) {
		newfood.setFoodid(oldfoodid);
		foodrepo.save(newfood);
		return newfood;
	}

	public Food deleteByFoodId(int foodId) {
		Food food = foodrepo.findById(foodId).get();
		foodrepo.delete(food);
		return food;

	}

	public List<Food> fetchAllFood() {
		return foodrepo.findAll();
	}
	public Food addExisitingFoodorderToExistingFood(int foodorderId,int foodId) {
		Food food=fetchByFoodId(foodId);
		Foodorder foodorder=foodorderdao.fetchByFoodOrderId(foodorderId);
		List<Foodorder>list=food.getFoodorder();
		list.add(foodorder);
		return saveFood(food);
	}
	public Food addNEwFoodorderToExistingFood(Foodorder newfoodorder,int foodId) {
		Food food=fetchByFoodId(foodId);
		Foodorder foodorder=foodorderdao.saveFoodOrder(newfoodorder);
		List<Foodorder>list=food.getFoodorder();
		list.add(foodorder);
		return saveFood(food);
	}

}
