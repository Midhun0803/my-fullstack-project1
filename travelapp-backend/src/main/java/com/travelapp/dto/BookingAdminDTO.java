package com.travelapp.dto;

public class BookingAdminDTO {

    private Long id;
    private String userName;
    private String listingTitle;
    private String status;
    
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getListingTitle() {
		return listingTitle;
	}
	public void setListingTitle(String listingTitle) {
		this.listingTitle = listingTitle;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
	public BookingAdminDTO(Long id, String userName, String listingTitle, String status) {
		super();
		this.id = id;
		this.userName = userName;
		this.listingTitle = listingTitle;
		this.status = status;
	}
	
	public BookingAdminDTO() {
		super();
	}
    
}
