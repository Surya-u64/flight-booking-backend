package com.flightbooking.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.flightbooking.entity.Booking;
import com.flightbooking.entity.Payment;
import com.flightbooking.projection.PaymentMode;
import com.flightbooking.projection.PaymentStatus;
import com.flightbooking.repository.PaymentRepository;


@Repository
public class PaymentDao {
	
	@Autowired
	private  PaymentRepository paymentRepository;

	public Payment recordPayment(Booking booking, Double amount) {
		Payment payment = new Payment();
		payment.setAmount(amount);
		payment.setPaymentMode(PaymentMode.CREDIT_CARD); //default mode
		payment.setPaymentStatus(PaymentStatus.PENDING); //default status
		payment.setBooking(booking);
		return payment;
	}

	public List<Payment> getAllPayments() {
		return paymentRepository.findAll();
	}

	public Payment getPaymentById(Long id) {
		return paymentRepository.findById(id).orElse(null);
	}
	
	public List<Payment> getPaymentByStatus(String status) {
		Enum<PaymentStatus> paymentStatus = PaymentStatus.valueOf(status.toUpperCase());
		return paymentRepository.findByPaymentStatus(paymentStatus);
	}
	
	public List<Payment> getPaymentByModeOfTransaction(String mode) {
		Enum<PaymentMode> paymentMode = PaymentMode.valueOf(mode.toUpperCase());
		return paymentRepository.findByPaymentMode(paymentMode);
	}
	
	public Payment getPaymentByBookingId(Long bookingId) {
		return paymentRepository.findByBookingId(bookingId);
	}
	
	public Payment updatePaymentStatus(Long paymentId, String status) {
		Payment payment = paymentRepository.findById(paymentId).orElse(null);
		
		
		if (payment != null) {
			payment.setPaymentStatus(PaymentStatus.valueOf(status.toUpperCase()));
			return paymentRepository.save(payment);
		}
		return null;
	}

	public List<Payment> getPaymentWhereAmountIsGreaterThanParticularValue(Double amount) {
		List<Payment> payment = paymentRepository.getPaymentWhereAmountIsGreaterThanParticularValue(amount);
		if(payment!=null) {
			return payment;
		}
		return null;
	}

	public Payment savePayment(Payment existingPayment) {
		return paymentRepository.save(existingPayment);
		
	}

	public Page<Payment> getPaymentWithPaginationAndSort(int pageNumber, int pageSize, String sortBy, String sortDir) {
		Sort sort = sortDir.equalsIgnoreCase("asc")
 	            ? Sort.by(sortBy).ascending()
 	            : Sort.by(sortBy).descending();
		return paymentRepository.findAll(PageRequest.of(pageNumber, pageSize, sort));
	}

}
