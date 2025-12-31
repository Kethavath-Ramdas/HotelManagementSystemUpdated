package com.qsp.HotelManagementSystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.qsp.HotelManagementSystem.dao.Paymentdao;
import com.qsp.HotelManagementSystem.dto.Payment;
import com.qsp.HotelManagementSystem.util.ResponseStructure;
import com.qsp.HotelManagementSystem.util.ResponseStructure1;

@Service
public class PaymentService {

	@Autowired
	Paymentdao paymentdao;

	@Autowired
	ResponseStructure<Payment> responseStructure;

	@Autowired
	ResponseStructure1<Payment> responseStructure1;

	public ResponseEntity<ResponseStructure<Payment>> savePayment(Payment payment) {
		responseStructure.setStatusCode(HttpStatus.CREATED.value());
		responseStructure.setMessage("Sucessfully inserted data in Database");
		responseStructure.setData(paymentdao.savePayment(payment));
		return new ResponseEntity<ResponseStructure<Payment>>(responseStructure, HttpStatus.CREATED);

	}

	public ResponseEntity<ResponseStructure<Payment>> fetchByPaymentId(int paymentId) {
		Payment payment = paymentdao.fetchByPaymentId(paymentId);
		if (payment != null) {
			responseStructure.setStatusCode(HttpStatus.FOUND.value());
			responseStructure.setMessage("Sucessfully inserted data in Database");
			responseStructure.setData(paymentdao.fetchByPaymentId(paymentId));
			return new ResponseEntity<ResponseStructure<Payment>>(responseStructure, HttpStatus.FOUND);
		} else {
			return null;
		}
	}

	public ResponseEntity<ResponseStructure<Payment>> updateByPaymentId(int OldpaymentId, Payment newPayment) {
		Payment payment = paymentdao.fetchByPaymentId(OldpaymentId);
		if (payment != null) {
			responseStructure.setStatusCode(HttpStatus.OK.value());
			responseStructure.setMessage("Sucessfully updated data in Database");
			responseStructure.setData(paymentdao.updateByPaymentId(OldpaymentId, newPayment));
			return new ResponseEntity<ResponseStructure<Payment>>(responseStructure, HttpStatus.OK);

		} else {
			return null;
		}
	}

	public ResponseEntity<ResponseStructure<Payment>> deleteByPaymentId(int paymentid) {
		Payment payment = paymentdao.fetchByPaymentId(paymentid);
		if (payment != null) {
			responseStructure.setStatusCode(HttpStatus.OK.value());
			responseStructure.setMessage("Sucessfully inserted data in Database");
			responseStructure.setData(paymentdao.deleteByPaymentId(paymentid));
			return new ResponseEntity<ResponseStructure<Payment>>(responseStructure, HttpStatus.OK);
		} else {
			return null;
		}
	}

	public ResponseEntity<ResponseStructure1<Payment>> fetchByAllPayment() {
		responseStructure1.setStatusCode(HttpStatus.FOUND.value());
		responseStructure1.setMessage("Sucessfully FetchededAll data from Database");
		responseStructure1.setData(paymentdao.fetchByAllPayment());
		return new ResponseEntity<ResponseStructure1<Payment>>(responseStructure1, HttpStatus.FOUND);
	}
}
