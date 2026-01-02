package com.flightbooking.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.flightbooking.entity.Passenger;
import com.flightbooking.repository.PassangerRepository;


@Repository
public class PassangerDao {

	@Autowired
	private  PassangerRepository passangerRepository;
	
	public Passenger savePassanger(Passenger passenger) {
		return passangerRepository.save(passenger);
	}

	public List<Passenger> getAllPassangers() {
		return passangerRepository.findAll();
	}

	public Passenger getPassangerById(Long id) {
		return passangerRepository.findById(id).orElse(null);
	}

	public List<Passenger> getPassangersByContactNo(Long contactNo) {
		return passangerRepository.findByContactNo(contactNo);
	}

	public Passenger updatePassanger(Passenger existingPassenger) {
		return passangerRepository.save(existingPassenger);
	}

	public List<Passenger> getPassangerByFlight(Long flightId) {
		return passangerRepository.findPassengersByFlightId(flightId);
	}

	public List<Passenger> getPassengersByIds(List<Long> ids) {
		return passangerRepository.findAllById(ids);
	}

	public Page<Passenger> getPassangerWithPaginationAndSorting(int pageNumber, int pageSize, String sortBy,
			String sortDir) {
		Sort sort = sortDir.equalsIgnoreCase("asc") 
				? Sort.by(sortBy).ascending()
				: Sort.by(sortBy).descending();
		return passangerRepository.findAll(PageRequest.of(pageNumber, pageSize,sort));
	}

}
