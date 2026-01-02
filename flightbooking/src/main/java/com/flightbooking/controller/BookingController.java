package com.flightbooking.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.flightbooking.dto.ResponseStructure;
import com.flightbooking.entity.Booking;
import com.flightbooking.entity.Passenger;
import com.flightbooking.entity.Payment;
import com.flightbooking.service.BookingService;


@RestController
@RequestMapping("/api/bookings")
public class BookingController {

	@Autowired
    private  BookingService bookingService;

    @PostMapping
    public ResponseEntity<ResponseStructure<Booking>> createBooking(@RequestBody Booking booking) {
        return bookingService.createBooking(booking);
    }

    @GetMapping
    public ResponseEntity<ResponseStructure<List<Booking>>> getAllBookings() {
        return bookingService.getAllBookings();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<Booking>> getBookingById(@PathVariable Long id) {
        return bookingService.getBookingById(id);
    }

    @GetMapping("/flight/{flightId}")
    public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByFlightId(@PathVariable Long flightId) {
        return bookingService.getBookingByFlightId(flightId);
    }

    @GetMapping("/date/{date}")
    public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByDate(@PathVariable String date) {
        LocalDate localDate = LocalDate.parse(date);
        return bookingService.getBookingByDate(localDate);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByStatus(@PathVariable String status) {
        return bookingService.getBookingByStatus(status);
    }

    @GetMapping("/passengers/{bookingId}")
    public ResponseEntity<ResponseStructure<List<Passenger>>> getAllPassengersByBookingId(@PathVariable Long bookingId) {
        return bookingService.getAllPassangersByBookingId(bookingId);
    }

    @GetMapping("/payment/{bookingId}")
    public ResponseEntity<ResponseStructure<Payment>> getPaymentDetailsByBookingId(@PathVariable Long bookingId) {
        return bookingService.getPaymentDetailsByBookingId(bookingId);
    }

    @PatchMapping("/updateStatus/{bookingId}")
    public ResponseEntity<ResponseStructure<Booking>> updateBookingStatus(@PathVariable Long bookingId, @RequestBody Map<String, String> status) {
        return bookingService.updateBookingStatus(bookingId, status.get("status"));
    }

    @DeleteMapping("/delete/{bookingId}")
    public ResponseEntity<ResponseStructure<Booking>> deleteBooking(@PathVariable Long bookingId) {
        return bookingService.deleteBooking(bookingId);
    }
    
    @GetMapping("/pagination-sorting")
    public ResponseEntity<ResponseStructure<Page<Booking>>> getBookingWithPaginationAndSorting(
    		 @RequestParam(defaultValue = "0") int pageNumber,
             @RequestParam(defaultValue = "10") int pageSize,
             @RequestParam(defaultValue = "price") String sortBy,
             @RequestParam(defaultValue = "asc") String sortDir){
    	
    	return bookingService.getBookingWithPaginationAndSorting(pageNumber, pageSize, sortBy, sortDir);
    }
    
}
