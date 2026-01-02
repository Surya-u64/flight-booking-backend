package com.flightbooking.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.flightbooking.entity.Payment;
import com.flightbooking.projection.PaymentMode;
import com.flightbooking.projection.PaymentStatus;


@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

	List<Payment> findByPaymentStatus(Enum<PaymentStatus> status);
	

	
	Payment findByBookingId(Long bookingId);



	List<Payment> findByPaymentMode(Enum<PaymentMode> mode);


	@Query("SELECT p FROM Payment p WHERE p.amount > :amount")
	List<Payment> getPaymentWhereAmountIsGreaterThanParticularValue(Double amount);

	

}
