package com.flightbooking.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.flightbooking.entity.Flight;
import com.flightbooking.repository.FlightRepository;


@Repository
public class FlightDao {
    
	@Autowired
	private  FlightRepository flightRepository;
	
	
	public Flight saveFlight(Flight flight) {
		return flightRepository.save(flight);
	}


	public Flight getFlightById(Long id) {
		return flightRepository.findById(id).orElse(null);
	}


	public List<Flight> getAllFlights() {
		return flightRepository.findAll();
	}


	public List<Flight> getFlightsBySourceAndDestination(String source, String destination) {
			return flightRepository.findBySourceAndDestination(source, destination);
	}


	public List<Flight> getFlightByAirline(String airline) {
		return flightRepository.findByAirline(airline);
	}
	
	public Flight updateFlight(Flight flight) {
		return flightRepository.save(flight);
	}


	public void deleteFlight(Long id) {
		flightRepository.deleteById(id);
		
	}


	public Page<Flight> getFlightWithPaginationAndSorting(int pageNumber, int pageSize, String sortBy,String sortDir) {
		
		Sort sort = sortDir.equalsIgnoreCase("asc")
	            ? Sort.by(sortBy).ascending()
	            : Sort.by(sortBy).descending();
		
		return flightRepository.findAll(PageRequest.of(pageNumber, pageSize,sort));
	}


	public List<Flight> saveListOfFlights(List<Flight> flights) {
		return flightRepository.saveAll(flights);
	}


	


	

	
}
