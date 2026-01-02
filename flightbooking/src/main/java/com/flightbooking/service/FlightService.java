package com.flightbooking.service;

import java.awt.print.Pageable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.flightbooking.dao.FlightDao;
import com.flightbooking.dto.ResponseStructure;
import com.flightbooking.entity.Flight;


@Service
public class FlightService {
	
	@Autowired
	private  FlightDao	flightDao; 
	
	
	public ResponseEntity<ResponseStructure<Flight>> saveFlight(Flight flight){
		
		ResponseStructure<Flight> response =new ResponseStructure<>();
				response.setStatusCode(HttpStatus.CREATED.value());
				response.setMessage("Flight details saved Successfully");
				response.setData(flightDao.saveFlight(flight));
				return new ResponseEntity<ResponseStructure<Flight>>(response,HttpStatus.CREATED);     
	}
	
	public ResponseEntity<ResponseStructure<List<Flight>>> addListOfFlights(List<Flight> flights){
		ResponseStructure<List<Flight>> response=new ResponseStructure<>();
		
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Flight details saved Successfully");
		response.setData(flightDao.saveListOfFlights(flights));
		return new ResponseEntity<ResponseStructure<List<Flight>>>(response,HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<List<Flight>>> getAllFlights(){
		ResponseStructure<List<Flight>> response=new ResponseStructure<>();
		List<Flight> flights=flightDao.getAllFlights();
		if(!flights.isEmpty()) {
			response.setStatusCode(HttpStatus.FOUND.value());
			response.setMessage("Flight details found Successfully");
			response.setData(flights);
			return new ResponseEntity<ResponseStructure<List<Flight>>>(response,HttpStatus.FOUND);
		}else {
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
			response.setMessage("Flight details not found");
			response.setData(null);
			return new ResponseEntity<ResponseStructure<List<Flight>>>(response,HttpStatus.NOT_FOUND);
		}
	}
	
	public ResponseEntity<ResponseStructure<Flight>> getFlightById(Long id){
		ResponseStructure<Flight> response=new ResponseStructure<>();
		Flight flight=flightDao.getFlightById(id);
		if(flight!=null) {
			response.setStatusCode(HttpStatus.FOUND.value());
			response.setMessage("Flight details found Successfully");
			response.setData(flight);
			return new ResponseEntity<ResponseStructure<Flight>>(response,HttpStatus.FOUND);
		}else {
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
			response.setMessage("Flight details not found");
			response.setData(null);
			return new ResponseEntity<ResponseStructure<Flight>>(response,HttpStatus.NOT_FOUND);
		}
	}
	
	
	public ResponseEntity<ResponseStructure<List<Flight>>> getFlightsBySourceAndDestination(String source,String destination){
		ResponseStructure<List<Flight>> response=new ResponseStructure<>();
		List<Flight> flights=flightDao.getFlightsBySourceAndDestination(source, destination);
		if(!flights.isEmpty()) {
			response.setStatusCode(HttpStatus.FOUND.value());
			response.setMessage("Flight details found Successfully");
			response.setData(flights);
			return new ResponseEntity<ResponseStructure<List<Flight>>>(response,HttpStatus.FOUND);
		}else {
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
			response.setMessage("Flight details not found");
			response.setData(null);
			return new ResponseEntity<ResponseStructure<List<Flight>>>(response,HttpStatus.NOT_FOUND);
		}
	}
	
	public ResponseEntity<ResponseStructure<List<Flight>>> getFlightByAirline(String airline){
		ResponseStructure<List<Flight>> response = new ResponseStructure<List<Flight>>();
		
		List<Flight> flights = flightDao.getFlightByAirline(airline);
		if(!flights.isEmpty()) {
			response.setStatusCode(HttpStatus.FOUND.value());
			response.setMessage("Flight details found Successfully");
			response.setData(flights);
			return new ResponseEntity<ResponseStructure<List<Flight>>>(response,HttpStatus.FOUND);
		}else {
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
			response.setMessage("Flight details not found");
			response.setData(null);
			return new ResponseEntity<ResponseStructure<List<Flight>>>(response,HttpStatus.NOT_FOUND);
		}
	}
	
	public ResponseEntity<ResponseStructure<Flight>> updateFlight(Long id, Flight flight) {
	    ResponseStructure<Flight> response = new ResponseStructure<>();

	  
	    Flight existingFlight = flightDao.getFlightById(id);

	    if (existingFlight == null) {
	        response.setStatusCode(HttpStatus.NOT_FOUND.value());
	        response.setMessage("Flight not found with id: " + id);
	        response.setData(null);
	        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
	    }

	    
	    if (flight.getAirline() != null && !flight.getAirline().isBlank()) {
	        existingFlight.setAirline(flight.getAirline());
	    }
	    if (flight.getSource() != null && !flight.getSource().isBlank()) {
	        existingFlight.setSource(flight.getSource());
	    }
	    if (flight.getDestination() != null && !flight.getDestination().isBlank()) {
	        existingFlight.setDestination(flight.getDestination());
	    }
	    if (flight.getDepartureDateTime() != null) {
	        existingFlight.setDepartureDateTime(flight.getDepartureDateTime());
	    }
	    if (flight.getArrivalDateTime() != null) {
	        existingFlight.setArrivalDateTime(flight.getArrivalDateTime());
	    }
	    if (flight.getTotalSeats() != null) {
	        existingFlight.setTotalSeats(flight.getTotalSeats());
	    }
	    if (flight.getPrice() != null) {
	        existingFlight.setPrice(flight.getPrice());
	    }

	   
	    Flight saved = flightDao.saveFlight(existingFlight);

	    response.setStatusCode(HttpStatus.OK.value());
	    response.setMessage("Flight updated successfully");
	    response.setData(saved);

	    return new ResponseEntity<>(response, HttpStatus.OK);
	}
	
	
	public ResponseEntity<ResponseStructure<Flight>> deleteFlight(Long id){
		ResponseStructure<Flight> response = new ResponseStructure<>();
		
		Flight existingFlight = flightDao.getFlightById(id);
		
		 if (existingFlight == null) {
		        response.setStatusCode(HttpStatus.NOT_FOUND.value());
		        response.setMessage("Flight not found with id: " + id);
		        response.setData(null);
		        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
		   }
		
		 flightDao.deleteFlight(id);
		 
		 response.setStatusCode(HttpStatus.OK.value());
		 response.setMessage("Flight Deleted Sucessfully");
		 response.setData(existingFlight);
		 
		 return new ResponseEntity<>(response,HttpStatus.OK);
		
	}
	
	public ResponseEntity<ResponseStructure<Page<Flight>>> getFlightWithPaginationAndSorting(
            int pageNumber, int pageSize, String sortBy, String sortDir) {

        Page<Flight> page = flightDao.getFlightWithPaginationAndSorting(pageNumber, pageSize, sortBy, sortDir);

        ResponseStructure<Page<Flight>> response = new ResponseStructure<>();
        if (page == null || !page.hasContent()) {
            response.setStatusCode(HttpStatus.NO_CONTENT.value());
            response.setMessage("No flights found");
            response.setData(Page.empty());
            return new ResponseEntity<>(response, HttpStatus.NO_CONTENT);
        }

        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Flight details found successfully");
        response.setData(page);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
	
	
}
