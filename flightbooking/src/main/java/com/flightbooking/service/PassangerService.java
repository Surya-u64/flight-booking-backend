package com.flightbooking.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.flightbooking.dao.PassangerDao;
import com.flightbooking.dto.ResponseStructure;
import com.flightbooking.entity.Flight;
import com.flightbooking.entity.Passenger;
import com.flightbooking.exception.InvalidRequestException;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class PassangerService {
	
	@Autowired
	private PassangerDao passangerDao;
	
	public ResponseEntity<ResponseStructure<Passenger>> savePassanger(Passenger passenger){
		
		ResponseStructure<Passenger> response = new ResponseStructure<Passenger>();
		
		if(passenger==null) {
			throw new InvalidRequestException("Passanger Details cannot be empty");
		}
		
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Passanger Details saved Sucessfully");
		response.setData(passangerDao.savePassanger(passenger));
		return new ResponseEntity<ResponseStructure<Passenger>>(response,HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<List<Passenger>>> getAllPassangers(){
		ResponseStructure<List<Passenger>> response=new ResponseStructure<>();
		List<Passenger> passengers=passangerDao.getAllPassangers();
		if(!passengers.isEmpty()) {
			response.setStatusCode(HttpStatus.FOUND.value());
			response.setMessage("Passangers details found Successfully");
			response.setData(passengers);
			return new ResponseEntity<ResponseStructure<List<Passenger>>>(response,HttpStatus.FOUND);
		}else {
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
			response.setMessage("Passangers details not found");
			response.setData(null);
			return new ResponseEntity<ResponseStructure<List<Passenger>>>(response,HttpStatus.NOT_FOUND);
		}
	}
	
	public ResponseEntity<ResponseStructure<Passenger>> getPassangerById(Long id){
		ResponseStructure<Passenger> response=new ResponseStructure<>();
		Passenger passenger=passangerDao.getPassangerById(id);
		if(passenger!=null) {
			response.setStatusCode(HttpStatus.FOUND.value());
			response.setMessage("Passanger details found Successfully");
			response.setData(passenger);
			return new ResponseEntity<ResponseStructure<Passenger>>(response,HttpStatus.FOUND);
		}else {
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
			response.setMessage("Passanger details not found");
			response.setData(null);
			return new ResponseEntity<ResponseStructure<Passenger>>(response,HttpStatus.NOT_FOUND);
		}
	}
	
	public ResponseEntity<ResponseStructure<List<Passenger>>> getPassangersByContactNo(Long contactNo){
		ResponseStructure<List<Passenger>> response=new ResponseStructure<>();
		List<Passenger> passengers=passangerDao.getPassangersByContactNo(contactNo);
		if(!passengers.isEmpty()) {
			response.setStatusCode(HttpStatus.FOUND.value());
			response.setMessage("Passanger details found Successfully");
			response.setData(passengers);
			return new ResponseEntity<ResponseStructure<List<Passenger>>>(response,HttpStatus.FOUND);
		}else {
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
			response.setMessage("Passanger details not found");
			response.setData(null);
			return new ResponseEntity<ResponseStructure<List<Passenger>>>(response,HttpStatus.NOT_FOUND);
		}
	}
	
	public ResponseEntity<ResponseStructure<List<Passenger>>> getPassangerByFlightId(Long flightId){
		ResponseStructure<List<Passenger>> response=new ResponseStructure<>();
		Flight flight=new Flight();
		flight.setId(flightId);
		List<Passenger> passengers=passangerDao.getPassangerByFlight(flightId);
		if(!passengers.isEmpty()) {
			response.setStatusCode(HttpStatus.FOUND.value());
			response.setMessage("Passanger details found Successfully");
			response.setData(passengers);
			return new ResponseEntity<ResponseStructure<List<Passenger>>>(response,HttpStatus.FOUND);
		}else {
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
			response.setMessage("Passanger details not found");
			response.setData(null);
			return new ResponseEntity<ResponseStructure<List<Passenger>>>(response,HttpStatus.NOT_FOUND);
		}
	}
	
	
	public ResponseEntity<ResponseStructure<Passenger>> updatePassanger(Long id,Passenger passenger){
		ResponseStructure<Passenger> response=new ResponseStructure<>();
		Passenger existingPassenger=passangerDao.getPassangerById(id);
		if(existingPassenger!=null) {
			existingPassenger.setName(passenger.getName());
			existingPassenger.setAge(passenger.getAge());
			existingPassenger.setGender(passenger.getGender());
			existingPassenger.setContactNo(passenger.getContactNo());
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Passanger details updated Successfully");
			response.setData(passangerDao.updatePassanger(existingPassenger));
			return new ResponseEntity<ResponseStructure<Passenger>>(response,HttpStatus.OK);
		}else {
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
			response.setMessage("Passanger details not found");
			response.setData(null);
			return new ResponseEntity<ResponseStructure<Passenger>>(response,HttpStatus.NOT_FOUND);
		}
	}
	
	public ResponseEntity<ResponseStructure<Page<Passenger>>> getPassangerWithPaginationAndSorting(  int pageNumber, int pageSize, String sortBy, String sortDir){
		ResponseStructure<Page<Passenger>> response=new ResponseStructure<>();
		Page<Passenger> passengers=passangerDao.getPassangerWithPaginationAndSorting(pageNumber, pageSize, sortBy, sortDir);
		if(passengers!=null && passengers.hasContent()) {
			response.setStatusCode(HttpStatus.FOUND.value());
			response.setMessage("Passanger details found Successfully");
			response.setData(passengers);
			return new ResponseEntity<ResponseStructure<Page<Passenger>>>(response,HttpStatus.FOUND);
		}else {
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
			response.setMessage("Passanger details not found");
			response.setData(null);
			return new ResponseEntity<ResponseStructure<Page<Passenger>>>(response,HttpStatus.NOT_FOUND);
		}
		
	}
	

}
