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

import com.qsp.HotelManagementSystem.dto.Foodorder;
import com.qsp.HotelManagementSystem.dto.Payment;
import com.qsp.HotelManagementSystem.service.FoodorderService;
import com.qsp.HotelManagementSystem.util.ResponseStructure;
import com.qsp.HotelManagementSystem.util.ResponseStructure1;

@RestController
public class FoodorderControler {
	@Autowired
	FoodorderService foodorderService;
@PostMapping("/saveFoodorder")
	public ResponseEntity<ResponseStructure<Foodorder>> saveFoodorder(@RequestBody Foodorder foodorder) {
		return foodorderService.saveFoodorder(foodorder);
	}
@GetMapping("/fetchByFoodOrderId")
	public ResponseEntity<ResponseStructure<Foodorder>> fetchByFoodOrderId(@RequestParam int foodOrderId) {
		return foodorderService.fetchByFoodOrderId(foodOrderId);
	}
@PutMapping("/updateByFoodOrderId")
	public ResponseEntity<ResponseStructure<Foodorder>> updateByFoodOrderId(@RequestParam int oldfoodOrderId,@RequestBody Foodorder newfoodorder) {
		return foodorderService.updateByFoodOrderId(oldfoodOrderId, newfoodorder);
	}
@DeleteMapping("/deleteByFoodOrderId")
	public ResponseEntity<ResponseStructure<Foodorder>> deleteByFoodOrderId(@RequestParam int foodOrderId) {
		return foodorderService.deleteByFoodOrderId(foodOrderId);
	}
@GetMapping("/fetchByAllFoodorder")
	public ResponseEntity<ResponseStructure1<Foodorder>> fetchByAllFoodorder() {
		return foodorderService.fetchByAllFoodorder();
	}
@PutMapping("/AddexsistingPaymentTOExsistingFoodorder")
public Foodorder AddexsistingPaymentTOExsistingFoodorder(@RequestParam int paymentid,@RequestParam int foodorderid ) {
	return AddexsistingPaymentTOExsistingFoodorder(paymentid, foodorderid);
}
@PutMapping("/AddNewPaymentTOExsistingFoodorder")
public Foodorder AddNewPaymentTOExsistingFoodorder(@RequestBody Payment payment,@RequestParam int foodorderid ) {
	return AddNewPaymentTOExsistingFoodorder(payment, foodorderid);
}

}
