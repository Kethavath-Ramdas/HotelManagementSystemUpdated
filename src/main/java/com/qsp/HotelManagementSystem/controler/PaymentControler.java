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

import com.qsp.HotelManagementSystem.dto.Payment;
import com.qsp.HotelManagementSystem.service.PaymentService;
import com.qsp.HotelManagementSystem.util.ResponseStructure;
import com.qsp.HotelManagementSystem.util.ResponseStructure1;

@RestController
public class PaymentControler {
	@Autowired
	PaymentService paymentService;
@PostMapping("/savePayment")
	public ResponseEntity<ResponseStructure<Payment>> savePayment(@RequestBody Payment payment) {
		return paymentService.savePayment(payment);

	}
@GetMapping("/fetchByPaymentId")
	public ResponseEntity<ResponseStructure<Payment>> fetchByPaymentId(@RequestParam int paymentId) {
		return paymentService.fetchByPaymentId(paymentId);
	}
@PutMapping("/updateByPaymentId")
	public ResponseEntity<ResponseStructure<Payment>> updateByPaymentId(@RequestParam int OldpaymentId, @RequestBody Payment newPayment) {
		return paymentService.updateByPaymentId(OldpaymentId, newPayment);

	}
@DeleteMapping("/deleteByPaymentId")
	public ResponseEntity<ResponseStructure<Payment>> deleteByPaymentId(@RequestParam int paymentid) {
		return paymentService.deleteByPaymentId(paymentid);
	}
@GetMapping("/fetchByAllPayment")
	public ResponseEntity<ResponseStructure1<Payment>> fetchByAllPayment() {
		return paymentService.fetchByAllPayment();
	}
}
