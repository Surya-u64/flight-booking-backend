package com.flightbooking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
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
import com.flightbooking.entity.Flight;
import com.flightbooking.service.FlightService;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/flights")
public class FlightController {

	@Autowired
    private  FlightService flightService;

    @PostMapping
    public ResponseEntity<ResponseStructure<Flight>> addFlight(@RequestBody Flight flight) {
        return flightService.saveFlight(flight);
    }
    
    @PostMapping("/batch")
    public ResponseEntity<ResponseStructure<List<Flight>>> addListOfFlights(@RequestBody List<Flight> flights) {
		return flightService.addListOfFlights(flights);
	}

    @GetMapping
    public ResponseEntity<ResponseStructure<List<Flight>>> getAllFlights() {
        return flightService.getAllFlights();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<Flight>> getFlightById(@PathVariable Long id) {
        return flightService.getFlightById(id);
    }

    @GetMapping("/search")
    public ResponseEntity<ResponseStructure<List<Flight>>> getFlightsBySourceAndDestination(
            @RequestParam String source,
            @RequestParam String destination) {
        return flightService.getFlightsBySourceAndDestination(source, destination);
    }

    @GetMapping("/airline")
    public ResponseEntity<ResponseStructure<List<Flight>>> getFlightsByAirline(@RequestParam String airline) {
        return flightService.getFlightByAirline(airline);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ResponseStructure<Flight>> updateFlight(
            @PathVariable Long id,
            @RequestBody Flight flight) {
        return flightService.updateFlight(id, flight);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseStructure<Flight>> deleteFlight(@PathVariable Long id) {
        return flightService.deleteFlight(id);
    }
    
    @GetMapping("/pagination-sorting")
    public ResponseEntity<ResponseStructure<Page<Flight>>> getFlightWithPaginationAndSorting(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(defaultValue = "price") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {

       
        return flightService.getFlightWithPaginationAndSorting(pageNumber, pageSize, sortBy, sortDir);
    }
    
}
