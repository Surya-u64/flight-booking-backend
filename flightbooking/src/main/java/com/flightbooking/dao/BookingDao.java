package com.flightbooking.dao;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.flightbooking.entity.Booking;
import com.flightbooking.entity.Passenger;
import com.flightbooking.projection.BookingStatus;
import com.flightbooking.repository.BookingRepository;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class BookingDao {

	@Autowired
	private  BookingRepository bookingRepository;
	
	
	public Booking saveBooking(Booking booking) {
		
	 return bookingRepository.save(booking);	
	}


	public List<Booking> getAllBookings() {
	 return bookingRepository.findAll();
	}


	public Booking getBookingById(Long id) {
		return bookingRepository.findById(id).orElse(null);
	}


	public List<Booking> getBookingByFlightId(Long flightId) {
		return bookingRepository.findByFlightId(flightId);
	}


	public List<Booking> getBookingByDate(LocalDate date) {
		return bookingRepository.findByBookingDate(date);
	}


	public List<Booking> getBookingByStatus(String status) {
		
		return bookingRepository.findByStatus(BookingStatus.valueOf(status.toUpperCase()));
	}


	public List<Passenger> getAllPassangersByBookingId(Long bookingId) {
		return bookingRepository.findPassengersByBookingId(bookingId);
	}


	public void deleteBooking(Long bookingId) {
		bookingRepository.deleteById(bookingId);
	}


	public Page<Booking> getBookingWithPaginationAndSorting(int pageNumber, int pageSize, String sortBy,
			String sortDir) {
		Sort sort = sortDir.equalsIgnoreCase("asc")? Sort.by(sortBy).ascending()
	            : Sort.by(sortBy).descending();
		
		return bookingRepository.findAll(PageRequest.of(pageNumber, pageSize,sort));
	}
}
