package com.flightbooking.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.flightbooking.entity.Passenger;


@Repository
public interface PassangerRepository extends JpaRepository<Passenger, Long>{

	List<Passenger> findByContactNo(Long contactNo);
	
	@Query("SELECT p FROM Passenger p WHERE p.booking.flight.id = :flightId")
	List<Passenger> findPassengersByFlightId(Long flightId);
	
}
