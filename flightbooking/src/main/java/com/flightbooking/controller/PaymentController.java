package com.flightbooking.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.flightbooking.dto.BookingConfirm;
import com.flightbooking.dto.ResponseStructure;
import com.flightbooking.entity.Payment;
import com.flightbooking.service.PaymentService;


@RestController
@RequestMapping("/api/payments")
public class PaymentController {

	@Autowired
    private  PaymentService paymentService; 
    
    @PostMapping("/record/{bookingId}")
    public ResponseEntity<ResponseStructure<Payment>> recordPayment(@PathVariable Long bookingId,
            @RequestBody Payment payment) {
    	return paymentService.recordPayment(bookingId, payment);
    }
    
    @GetMapping
    public ResponseEntity<ResponseStructure<List<Payment>>> getAllPayments() {
        return paymentService.getAllPayments();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<Payment>> getPaymentById(@PathVariable Long id) {
        return paymentService.getPaymentById(id);
    }
    
    @GetMapping("/status/{status}")
    public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByStatus(@PathVariable String status) {
        return paymentService.getPaymentByStatus(status);
    }
    
    @GetMapping("/mode/{mode}")
    public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByMode(@PathVariable String mode) {
        return paymentService.getPaymentByModeOfTransaction(mode);
    }
    
    @GetMapping("/booking/{bookingId}")
    public ResponseEntity<ResponseStructure<Payment>> getPaymentByBookingId(@PathVariable Long bookingId) {
        return paymentService.getPaymentByBookingId(bookingId);
    }
    
    @PatchMapping("/updateStatus/{paymentId}")
    public ResponseEntity<ResponseStructure<Payment>> updatePaymentStatus(
            @PathVariable Long paymentId, 
            @RequestBody Map<String, String> request) {
        return paymentService.updatePaymentStatus(paymentId, request.get("status"));
    }
    
    @PatchMapping("/confirm")
    public ResponseEntity<ResponseStructure<BookingConfirm>> bookingConfirm( 
			@RequestBody BookingConfirm request) {
		return paymentService.bookingConfirm(request);
	}
    
    @GetMapping("/amountGreaterThan/{amount}")
    public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentWhereAmountIsGreaterThanParticularValue(@PathVariable Double amount) {
        return paymentService.getPaymentWhereAmountIsGreaterThanParticularValue(amount);
    }
    
    @GetMapping("/pagination-sorting")
    public ResponseEntity<ResponseStructure<Page<Payment>>> getPaymentWithPaginationAndSorting( 
    		@RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(defaultValue = "price") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir){
    	return paymentService.getPaymentWithPaginationAndSorting(pageNumber, pageSize, sortBy, sortDir);
    }
}
