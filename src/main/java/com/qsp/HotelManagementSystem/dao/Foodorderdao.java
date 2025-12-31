package com.qsp.HotelManagementSystem.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.qsp.HotelManagementSystem.dto.Foodorder;
import com.qsp.HotelManagementSystem.dto.Payment;
import com.qsp.HotelManagementSystem.repo.Foodorderrepo;

@Repository
public class Foodorderdao {
	@Autowired
	Foodorderrepo foodorderrepo;
	@Autowired
	Paymentdao paymentdao;

	public Foodorder saveFoodOrder(Foodorder foodorder) {
		return foodorderrepo.save(foodorder);
	}

	public Foodorder fetchByFoodOrderId(int foodOrderId) {
		Optional<Foodorder>foodorder= foodorderrepo.findById(foodOrderId);
		if(foodorder.isPresent()) {
			return foodorder.get();
		}
		return null;
	}

	public Foodorder updateByFoodOrderId(int oldfoodOrderId, Foodorder newfoodorder) {
		newfoodorder.setFoodorderid(oldfoodOrderId);
		return foodorderrepo.save(newfoodorder);
	}

	public Foodorder deleteByFoodOrderId(int foodOrderId) {
		Foodorder foodOrder = foodorderrepo.findById(foodOrderId).get();
		foodorderrepo.delete(foodOrder);
		return foodOrder;
	}

	public List<Foodorder> fetchByAllFoodorder() {
		return foodorderrepo.findAll();
	}
	public Foodorder AddexsistingPaymentTOExsistingFoodorder(int paymentid,int foodorderid ) {
		      Foodorder foodorder= fetchByFoodOrderId(foodorderid);
		            Payment payment= paymentdao.fetchByPaymentId(paymentid);
		                foodorder.setPayment(payment);
		                return saveFoodOrder(foodorder);
				
	}
	public Foodorder AddNewPaymentTOExsistingFoodorder(Payment payment,int foodorderid ) {
	      Foodorder foodorder= fetchByFoodOrderId(foodorderid);
          foodorder.setPayment(payment);
          return saveFoodOrder(foodorder);
	
	}

}
