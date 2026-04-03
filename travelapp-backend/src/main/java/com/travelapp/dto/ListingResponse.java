package com.travelapp.dto;

import com.travelapp.entity.ListingStatus;

public class ListingResponse {

    private Long id;
    private String title;
    private String description;
    private String location;
    private Double pricePerNight;
    private String imageUrl;

    private String hostName;
    private String hostEmail;

    private ListingStatus status; 
    private String rejectionReason;

    public ListingResponse(
            Long id,
            String title,
            String description,
            String location,
            Double pricePerNight,
            String imageUrl,
            String hostName,
            String hostEmail,
            ListingStatus status,
            String rejectionReason
    ) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.location = location;
        this.pricePerNight = pricePerNight;
        this.imageUrl = imageUrl;
        this.hostName = hostName;
        this.hostEmail = hostEmail;
        this.status = status;
        this.rejectionReason = rejectionReason;
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public Double getPricePerNight() {
		return pricePerNight;
	}

	public void setPricePerNight(Double pricePerNight) {
		this.pricePerNight = pricePerNight;
	}

	public String getImageUrl() {
		return imageUrl;
	}

	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

	public String getHostName() {
		return hostName;
	}

	public void setHostName(String hostName) {
		this.hostName = hostName;
	}

	public String getHostEmail() {
		return hostEmail;
	}

	public void setHostEmail(String hostEmail) {
		this.hostEmail = hostEmail;
	}

	public ListingStatus getStatus() {
		return status;
	}

	public void setStatus(ListingStatus status) {
		this.status = status;
	}

	public String getRejectionReason() {
		return rejectionReason;
	}

	public void setRejectionReason(String rejectionReason) {
		this.rejectionReason = rejectionReason;
	}
    
    
}