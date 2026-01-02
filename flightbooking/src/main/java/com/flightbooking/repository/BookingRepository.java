package com.flightbooking.repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.flightbooking.entity.Booking;
import com.flightbooking.entity.Passenger;
import com.flightbooking.projection.BookingStatus;

public interface BookingRepository extends JpaRepository<Booking, Long> {

	List<Booking> findByFlightId(Long flightId);
	
	@Query("SELECT b FROM Booking b WHERE DATE(b.bookingDate) = :date")
	List<Booking> findByBookingDate(LocalDate date);

	
	List<Booking> findByStatus(Enum<BookingStatus> status);
	
	@Query("SELECT p FROM Booking b JOIN b.passengers p WHERE b.id = :bookingId")
	List<Passenger> findPassengersByBookingId(Long bookingId);


	
}
