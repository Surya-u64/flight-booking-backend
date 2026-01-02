package com.flightbooking.dto;

import java.util.List;


public class BookingRequest {
	private Long flightId;
	private List<Long> passengerIds;
	private List<String> seats;
	
	public Long getFlightId() {
		return flightId;
	}
	public void setFlightId(Long flightId) {
		this.flightId = flightId;
	}
	public List<Long> getPassengerIds() {
		return passengerIds;
	}
	public void setPassengerIds(List<Long> passengerIds) {
		this.passengerIds = passengerIds;
	}
	public List<String> getSeats() {
		return seats;
	}
	public void setSeats(List<String> seats) {
		this.seats = seats;
	}
	
	
	
}
