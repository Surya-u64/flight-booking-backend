package com.flightbooking.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.flightbooking.dao.BookingDao;
import com.flightbooking.dao.PaymentDao;
import com.flightbooking.dto.BookingConfirm;
import com.flightbooking.dto.ResponseStructure;
import com.flightbooking.entity.Booking;
import com.flightbooking.entity.Payment;
import com.flightbooking.projection.BookingStatus;
import com.flightbooking.projection.PaymentMode;
import com.flightbooking.projection.PaymentStatus;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PaymentService {

	@Autowired
    private  PaymentDao paymentDao;
    @Autowired
    private  BookingDao bookingDao;
    
    public ResponseEntity<ResponseStructure<Payment>> recordPayment(Long bookingId, Payment payment) {
    	ResponseStructure<Payment> response = new ResponseStructure<>();
    	Booking booking = bookingDao.getBookingById(bookingId);

        Payment toSave = paymentDao.getPaymentByBookingId(bookingId);
        if (toSave == null) {
            toSave = new Payment();
            toSave.setBooking(booking);
        }

        toSave.setAmount(payment.getAmount());
        toSave.setPaymentMode(payment.getPaymentMode());
        toSave.setPaymentStatus(PaymentStatus.PENDING);

        toSave = paymentDao.savePayment(toSave);
        booking.setPayment(toSave);

        response.setStatusCode(HttpStatus.CREATED.value());
        response.setMessage("Payment Record Added Sucessfully");
        response.setData(toSave);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
	}

    public ResponseEntity<ResponseStructure<List<Payment>>> getAllPayments() {
        ResponseStructure<List<Payment>> response = new ResponseStructure<>();
        List<Payment> payments = paymentDao.getAllPayments();
        if (payments.isEmpty()) {
            response.setStatusCode(404);
            response.setMessage("No payments found");
            response.setData(null);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
        response.setStatusCode(200);
        response.setMessage("Payments retrieved successfully");
        response.setData(payments);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    public ResponseEntity<ResponseStructure<Payment>> getPaymentById(Long id) {
        ResponseStructure<Payment> response = new ResponseStructure<>();
        Payment payment = paymentDao.getPaymentById(id);
        if (payment == null) {
            response.setStatusCode(404);
            response.setMessage("Payment not found with id: " + id);
            response.setData(null);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
        response.setStatusCode(200);
        response.setMessage("Payment retrieved successfully");
        response.setData(payment);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByStatus(String status) {
        ResponseStructure<List<Payment>> response = new ResponseStructure<>();
       
        List<Payment> payments = paymentDao.getPaymentByStatus(status);
        if (payments.isEmpty()) {
            response.setStatusCode(404);
            response.setMessage("No payments found with status: " + status);
            response.setData(null);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
        response.setStatusCode(200);
        response.setMessage("Payments retrieved successfully");
        response.setData(payments);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByModeOfTransaction(String mode) {
        ResponseStructure<List<Payment>> response = new ResponseStructure<>();
      
        List<Payment> payments = paymentDao.getPaymentByModeOfTransaction(mode);
        if (payments.isEmpty()) {
            response.setStatusCode(404);
            response.setMessage("No payments found with mode: " + mode);
            response.setData(null);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
        response.setStatusCode(200);
        response.setMessage("Payments retrieved successfully");
        response.setData(payments);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    public ResponseEntity<ResponseStructure<Payment>> getPaymentByBookingId(Long bookingId) {
        ResponseStructure<Payment> response = new ResponseStructure<>();
        Payment payment = paymentDao.getPaymentByBookingId(bookingId);
        if (payment == null) {
            response.setStatusCode(404);
            response.setMessage("Payment not found for booking id: " + bookingId);
            response.setData(null);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
        response.setStatusCode(200);
        response.setMessage("Payment retrieved successfully");
        response.setData(payment);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    public ResponseEntity<ResponseStructure<Payment>> updatePaymentStatus(Long id,String status) {
        ResponseStructure<Payment> response = new ResponseStructure<>();
        Payment updatedPayment = paymentDao.updatePaymentStatus(id,status);
        response.setStatusCode(200);
        response.setMessage("Payment status updated successfully");
        response.setData(updatedPayment);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
    public ResponseEntity<ResponseStructure<BookingConfirm>> bookingConfirm(BookingConfirm paymentConfirm) {
		ResponseStructure<BookingConfirm> response = new ResponseStructure<>();
		
		Long bookingID = paymentConfirm.getBookingId();
		Booking booking = bookingDao.getBookingById(bookingID);
		
		Payment existingPayment = booking.getPayment();
		
		String paymentMode = paymentConfirm.getPaymentMode();
		Double amount = paymentConfirm.getAmount();
		
		
		if (existingPayment == null) {
			response.setStatusCode(404);
			response.setMessage("Payment not found with id: " + existingPayment.getId());
			response.setData(null);
			return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
		}
		if(!existingPayment.getAmount().equals(amount)) {
			booking.setStatus(BookingStatus.CANCELLED);
			response.setStatusCode(400);
			response.setMessage("Payment amount mismatch");
			response.setData(null);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
		existingPayment.setPaymentMode(PaymentMode.valueOf(paymentMode.toUpperCase()));
		existingPayment.setPaymentStatus(PaymentStatus.SUCCESS);
		booking.setStatus(BookingStatus.CONFIRMED);
		paymentDao.savePayment(existingPayment);
		
		response.setStatusCode(200);
		response.setMessage("Payment confirmed successfully");
		response.setData(paymentConfirm);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentWhereAmountIsGreaterThanParticularValue(
			Double amount) {
		ResponseStructure<List<Payment>> response = new ResponseStructure<>();
		List<Payment> payments = paymentDao.getPaymentWhereAmountIsGreaterThanParticularValue(amount);
		if (payments == null || payments.isEmpty()) {
			response.setStatusCode(404);
			response.setMessage("No payments found with amount greater than: " + amount);
			response.setData(null);
			return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
		}
		response.setStatusCode(200);
		response.setMessage("Payments retrieved successfully");
		response.setData(payments);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Page<Payment>>> getPaymentWithPaginationAndSorting(  int pageNumber, int pageSize, String sortBy, String sortDir){
		ResponseStructure<Page<Payment>> response = new ResponseStructure<Page<Payment>>();
			Page<Payment> payments = paymentDao.getPaymentWithPaginationAndSort(pageNumber, pageSize, sortBy, sortDir);
			if(payments==null || !payments.hasContent()) {
				response.setStatusCode(HttpStatus.NO_CONTENT.value());
				response.setMessage("No payments found");
				response.setData(null);
				return new ResponseEntity<ResponseStructure<Page<Payment>>>(response,HttpStatus.NO_CONTENT);
			}
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Payments retrieved successfully");
			response.setData(payments);
			return new ResponseEntity<ResponseStructure<Page<Payment>>>(response,HttpStatus.OK);
	}
	
}