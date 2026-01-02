package com.flightbooking.service;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.flightbooking.dao.BookingDao;
import com.flightbooking.dao.FlightDao;
import com.flightbooking.dao.PaymentDao;
import com.flightbooking.dto.ResponseStructure;
import com.flightbooking.entity.Booking;
import com.flightbooking.entity.Flight;
import com.flightbooking.entity.Passenger;
import com.flightbooking.entity.Payment;
import com.flightbooking.projection.BookingStatus;


@Service
public class BookingService {

	@Autowired
	private  BookingDao bookingDao;
	
	@Autowired
	private  FlightDao flightDao;
	
	@Autowired
	private PaymentDao paymentDao;

	public ResponseEntity<ResponseStructure<Booking>> createBooking(Booking booking) {
		ResponseStructure<Booking> response = new ResponseStructure<>();
		
		Flight flight = flightDao.getFlightById(booking.getFlight().getId());
	
		if(flight == null) {
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
			response.setMessage("Flight not found with id: " + booking.getFlight().getId());
			response.setData(null);
			return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
		}
		
		booking.setFlight(flight);
		booking.setStatus(BookingStatus.PENDING);
		
		Double totalAmount = flight.getPrice().doubleValue() * booking.getPassengers().size();
		Payment payment = paymentDao.recordPayment(booking, totalAmount);
		booking.setPayment(payment);
		
		for (Passenger passenger : booking.getPassengers()) {
			passenger.setBooking(booking);
		}
		
		Booking savedBooking = bookingDao.saveBooking(booking);
		
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Flight booked successfully");
		response.setData(savedBooking);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	public ResponseEntity<ResponseStructure<List<Booking>>> getAllBookings(){
		ResponseStructure<List<Booking>> responseStructure = new ResponseStructure<>();
		List<Booking> bookings = bookingDao.getAllBookings();
		if(bookings.isEmpty()) {
			responseStructure.setStatusCode(404);
			responseStructure.setMessage("No bookings found");
			responseStructure.setData(null);
			return ResponseEntity.badRequest().body(responseStructure);
		}
		responseStructure.setStatusCode(200);
		responseStructure.setMessage("Bookings retrieved successfully");
		responseStructure.setData(bookings);
		return new ResponseEntity<>(responseStructure, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Booking>> getBookingById(Long id){
		ResponseStructure<Booking> responseStructure = new ResponseStructure<>();
		Booking booking = bookingDao.getBookingById(id);
		if(booking == null) {
			responseStructure.setStatusCode(404);
			responseStructure.setMessage("Booking not found");
			responseStructure.setData(null);
			return ResponseEntity.badRequest().body(responseStructure);
		}
		responseStructure.setStatusCode(200);
		responseStructure.setMessage("Booking retrieved successfully");
		responseStructure.setData(booking);
		return new ResponseEntity<>(responseStructure, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByFlightId(Long flightId){
		ResponseStructure<List<Booking>> responseStructure = new ResponseStructure<>();
		List<Booking> bookings = bookingDao.getBookingByFlightId(flightId);
		if(bookings.isEmpty()) {
			responseStructure.setStatusCode(404);
			responseStructure.setMessage("No bookings found for the flight");
			responseStructure.setData(null);
			return ResponseEntity.badRequest().body(responseStructure);
		}
		responseStructure.setStatusCode(200);
		responseStructure.setMessage("Bookings retrieved successfully");
		responseStructure.setData(bookings);
		return new ResponseEntity<>(responseStructure, HttpStatus.OK);
		
	}
	
	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByDate(LocalDate date){
		
		ResponseStructure<List<Booking>> responseStructure = new ResponseStructure<>();
		List<Booking> bookings = bookingDao.getBookingByDate(date);
		if(bookings.isEmpty()) {
			responseStructure.setStatusCode(404);
			responseStructure.setMessage("No bookings found for the date");
			responseStructure.setData(null);
			return ResponseEntity.badRequest().body(responseStructure);
		}
		responseStructure.setStatusCode(200);
		responseStructure.setMessage("Bookings retrieved successfully");
		responseStructure.setData(bookings);
		return new ResponseEntity<>(responseStructure, HttpStatus.OK);
		
	}
	
	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByStatus(String status){
		
		ResponseStructure<List<Booking>> responseStructure = new ResponseStructure<>();
		List<Booking> bookings = bookingDao.getBookingByStatus(status);
		if(bookings.isEmpty()) {
			responseStructure.setStatusCode(404);
			responseStructure.setMessage("No bookings found for the status");
			responseStructure.setData(null);
			return ResponseEntity.badRequest().body(responseStructure);
		}
		responseStructure.setStatusCode(200);
		responseStructure.setMessage("Bookings retrieved successfully");
		responseStructure.setData(bookings);
		return new ResponseEntity<>(responseStructure, HttpStatus.OK);
		
	}
	
	public ResponseEntity<ResponseStructure<List<Passenger>>> getAllPassangersByBookingId(Long bookingId){
		ResponseStructure<List<Passenger>> responseStructure = new ResponseStructure<>();
		 List<Passenger> passengers = bookingDao.getAllPassangersByBookingId(bookingId);

	        if (passengers == null || passengers.isEmpty()) {
	            responseStructure.setStatusCode(404);
	            responseStructure.setMessage("No passengers found for the booking");
	            responseStructure.setData(Collections.emptyList());
	            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(responseStructure);
	        }

	        responseStructure.setStatusCode(200);
	        responseStructure.setMessage("Passengers retrieved successfully");
	        responseStructure.setData(passengers);
	        return ResponseEntity.ok(responseStructure);
		
	}
	
	public ResponseEntity<ResponseStructure<Payment>> getPaymentDetailsByBookingId(Long bookingId){
		ResponseStructure<Payment> responseStructure = new ResponseStructure<>();
		Booking booking = bookingDao.getBookingById(bookingId);
		if(booking == null || booking.getPayment() == null) {
			responseStructure.setStatusCode(404);
			responseStructure.setMessage("Payment details not found for the booking");
			responseStructure.setData(null);
			return ResponseEntity.badRequest().body(responseStructure);
		}
		responseStructure.setStatusCode(200);
		responseStructure.setMessage("Payment details retrieved successfully");
		responseStructure.setData(booking.getPayment());
		return new ResponseEntity<>(responseStructure, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Booking>> updateBookingStatus(Long bookingId, String status){
		ResponseStructure<Booking> responseStructure = new ResponseStructure<>();
		Booking booking = bookingDao.getBookingById(bookingId);
		if(booking == null) {
			responseStructure.setStatusCode(404);
			responseStructure.setMessage("Booking not found");
			responseStructure.setData(null);
			return ResponseEntity.badRequest().body(responseStructure);
		}
		booking.setStatus(BookingStatus.valueOf(status.toUpperCase()));
		Booking updatedBooking = bookingDao.saveBooking(booking);
		responseStructure.setStatusCode(200);
		responseStructure.setMessage("Booking status updated successfully");
		responseStructure.setData(updatedBooking);
		return new ResponseEntity<>(responseStructure, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Booking>> deleteBooking(Long bookingId){
		ResponseStructure<Booking> response = new ResponseStructure<>();
		Booking booking = bookingDao.getBookingById(bookingId);
		if(booking == null) {
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
			response.setMessage("Booking not found with id: " + bookingId);
			response.setData(null);
			return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
		}
		bookingDao.deleteBooking(bookingId);
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Booking deleted successfully");
		response.setData(booking);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Page<Booking>>> getBookingWithPaginationAndSorting(
			int pageNumber, int pageSize, String sortBy, String sortDir) {

		ResponseStructure<Page<Booking>> response = new ResponseStructure<>();
		Page<Booking> bookings = bookingDao.getBookingWithPaginationAndSorting(pageNumber, pageSize, sortBy, sortDir);

		if (bookings.isEmpty()) {
			response.setStatusCode(HttpStatus.NO_CONTENT.value());
			response.setMessage("No bookings found");
			response.setData(null);
			return new ResponseEntity<>(response, HttpStatus.NO_CONTENT);
		}

		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Bookings retrieved successfully");
		response.setData(bookings);
		return ResponseEntity.ok(response);
}
}
