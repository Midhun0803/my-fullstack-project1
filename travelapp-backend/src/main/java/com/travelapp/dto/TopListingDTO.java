package com.travelapp.dto;

public class TopListingDTO {
	
	private String title;
    private Long bookingCount;
    
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public Long getBookingCount() {
		return bookingCount;
	}
	public void setBookingCount(Long bookingCount) {
		this.bookingCount = bookingCount;
	}
	
	public TopListingDTO(String title, Long bookingCount) {
		super();
		this.title = title;
		this.bookingCount = bookingCount;
	}
	public TopListingDTO() {
		super();
	}
    

}

