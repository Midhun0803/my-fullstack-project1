package com.travelapp.dto;

import java.time.LocalDate;

public class BookingRequest {
	
    private Long listingId;
    private LocalDate checkIn;
    private LocalDate checkOut;
    
	public BookingRequest(Long listingId, LocalDate checkIn, LocalDate checkOut) {
		super();
		this.listingId = listingId;
		this.checkIn = checkIn;
		this.checkOut = checkOut;
	}

	public BookingRequest() {
		super();
	}

	public Long getListingId() {
		return listingId;
	}

	public void setListingId(Long listingId) {
		this.listingId = listingId;
	}

	public LocalDate getCheckIn() {
		return checkIn;
	}

	public void setCheckIn(LocalDate checkIn) {
		this.checkIn = checkIn;
	}

	public LocalDate getCheckOut() {
		return checkOut;
	}

	public void setCheckOut(LocalDate checkOut) {
		this.checkOut = checkOut;
	}

}

