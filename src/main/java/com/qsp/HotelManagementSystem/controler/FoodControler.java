package com.qsp.HotelManagementSystem.controler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.qsp.HotelManagementSystem.dto.Food;
import com.qsp.HotelManagementSystem.dto.Foodorder;
import com.qsp.HotelManagementSystem.service.FoodService;
import com.qsp.HotelManagementSystem.util.ResponseStructure;
import com.qsp.HotelManagementSystem.util.ResponseStructure1;
@RestController
public class FoodControler {
@Autowired
FoodService foodService;

@PostMapping("/saveFood")
	public ResponseEntity<ResponseStructure<Food>> saveFood(@RequestBody Food food) {
		return foodService.saveFood(food);
	}
@GetMapping("/fetchByFoodId")
	public ResponseEntity<ResponseStructure<Food>> fetchByFoodId(@RequestParam int foodId) {
		return foodService.fetchByFoodId(foodId);
	}
@PutMapping("/updateByFoodId")
	public ResponseEntity<ResponseStructure<Food>> updateByFoodId(@RequestParam int oldfoodid,@RequestBody Food newfood) {
		return foodService.updateByFoodId(oldfoodid, newfood);
	}
@DeleteMapping("/deleteByFoodId")
	public ResponseEntity<ResponseStructure<Food>> deleteByFoodId(@RequestParam int foodId) {
		return foodService.deleteByFoodId(foodId);

	}
@GetMapping("/fetchAllFood")
	public ResponseEntity<ResponseStructure1<Food>> fetchAllFood() {
		return foodService.fetchAllFood();
	}
public Food addExisitingFoodorderToExistingFood(int foodorderId,int foodId) {
return foodService.addExisitingFoodorderToExistingFood(foodorderId, foodId);
}
public Food addNEwFoodorderToExistingFood(Foodorder newfoodorder,int foodId) {
return foodService.addNEwFoodorderToExistingFood(newfoodorder, foodId);
}
}
