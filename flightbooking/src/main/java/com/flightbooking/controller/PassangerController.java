package com.flightbooking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.flightbooking.dto.ResponseStructure;
import com.flightbooking.entity.Passenger;
import com.flightbooking.service.PassangerService;


@RestController
@RequestMapping("/api/passengers")
public class PassangerController {
	
	@Autowired
	private  PassangerService passangerService;
	
	@PostMapping()
	public ResponseEntity<ResponseStructure<Passenger>> addPassenger( @RequestBody Passenger passenger) {
		return passangerService.savePassanger(passenger);
	}
	
	@GetMapping()
	public ResponseEntity<ResponseStructure<List<Passenger>>> getAllPassangers(){
		return passangerService.getAllPassangers();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Passenger>> getPassangerById(@PathVariable Long id){
		return passangerService.getPassangerById(id);
	}
	
	@GetMapping("/contact/{contactNo}")
	public ResponseEntity<ResponseStructure<List<Passenger>>> getPassangersByContactNo(@PathVariable Long contactNo){
		return passangerService.getPassangersByContactNo(contactNo);
	}
	
	@GetMapping("/flight/{flightId}")
	public ResponseEntity<ResponseStructure<List<Passenger>>> getPassangerByFlightId(@PathVariable Long flightId){
		return passangerService.getPassangerByFlightId(flightId);
	}
	
	@PatchMapping("/update/{id}")
	public ResponseEntity<ResponseStructure<Passenger>> updatePassanger( @PathVariable Long id , @RequestBody Passenger passenger){
		return passangerService.updatePassanger(id, passenger);
	}
	
	@GetMapping("/pagination-sorting")
	public ResponseEntity<ResponseStructure<Page<Passenger>>> getPassangerWithPaginationAndSorting(
			 @RequestParam(defaultValue = "0") int pageNumber,
	            @RequestParam(defaultValue = "10") int pageSize,
	            @RequestParam(defaultValue = "price") String sortBy,
	            @RequestParam(defaultValue = "asc") String sortDir){
		return passangerService.getPassangerWithPaginationAndSorting(pageNumber, pageSize, sortBy, sortDir);
	}

}
