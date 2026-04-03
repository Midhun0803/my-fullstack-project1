package com.travelapp.dto;

public class ListingRequest {
	
    private String title;
    private String description;
    private String location;
    private Double pricePerNight;
    private String imageUrl;
    
    private boolean wifi;
    private boolean ac;
    private boolean pool;
    private boolean parking;

	public ListingRequest(String title, String description, String location, Double pricePerNight, String imageUrl,
			boolean wifi, boolean ac, boolean pool, boolean parking) {
		super();
		this.title = title;
		this.description = description;
		this.location = location;
		this.pricePerNight = pricePerNight;
		this.imageUrl = imageUrl;
		this.wifi = wifi;
		this.ac = ac;
		this.pool = pool;
		this.parking = parking;
	}

	public boolean isWifi() {
		return wifi;
	}

	public void setWifi(boolean wifi) {
		this.wifi = wifi;
	}

	public boolean isAc() {
		return ac;
	}

	public void setAc(boolean ac) {
		this.ac = ac;
	}

	public boolean isPool() {
		return pool;
	}

	public void setPool(boolean pool) {
		this.pool = pool;
	}

	public boolean isParking() {
		return parking;
	}

	public void setParking(boolean parking) {
		this.parking = parking;
	}

	public ListingRequest() {
		super();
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

}
