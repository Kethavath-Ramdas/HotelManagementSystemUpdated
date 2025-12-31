package com.qsp.HotelManagementSystem.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.qsp.HotelManagementSystem.dto.Payment;
import com.qsp.HotelManagementSystem.repo.Paymentrepo;

@Repository
public class Paymentdao {
	@Autowired
	Paymentrepo paymentrepo;

	public Payment savePayment(Payment payment) {
		return paymentrepo.save(payment);
	}

	public Payment fetchByPaymentId(int paymentId) {
		Optional<Payment>payment= paymentrepo.findById(paymentId);
		if(payment.isPresent()) {
			return payment.get();
		}
		return null;
	}

	public Payment updateByPaymentId(int OldpaymentId, Payment newPayment) {
		newPayment.setPaymentid(OldpaymentId);
		return paymentrepo.save(newPayment);

	}

	public Payment deleteByPaymentId(int paymentid) {
		Payment payment = paymentrepo.findById(paymentid).get();
		paymentrepo.delete(payment);
		return payment;
	}

	public List<Payment> fetchByAllPayment() {
		return paymentrepo.findAll();
	}
}
