package com.travelapp.entity;

import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Listing {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(length = 2000)
    private String description;

    private String location;
    private Double pricePerNight;
    private String imageUrl;
    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "host_id")
    private User host;

    @JsonIgnore
    @OneToMany(mappedBy = "listing", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Booking> bookings;
    
    @Enumerated(EnumType.STRING)
    private ListingStatus status = ListingStatus.PENDING;
    
    @Column(length = 500)
    private String rejectionReason;
    
    private boolean wifi;
    private boolean ac;
    private boolean pool;
    private boolean parking;

	public Listing(String title, String description, String location, Double pricePerNight, String imageUrl,
			LocalDateTime createdAt, User host, List<Booking> bookings, ListingStatus status, boolean wifi, boolean ac,
			boolean pool, boolean parking) {
		super();
		this.title = title;
		this.description = description;
		this.location = location;
		this.pricePerNight = pricePerNight;
		this.imageUrl = imageUrl;
		this.createdAt = createdAt;
		this.host = host;
		this.bookings = bookings;
		this.status = status;
		this.wifi = wifi;
		this.ac = ac;
		this.pool = pool;
		this.parking = parking;
	}

	
	public String getRejectionReason() {
		return rejectionReason;
	}

	public void setRejectionReason(String rejectionReason) {
		this.rejectionReason = rejectionReason;
	}

	public ListingStatus getStatus() {
		return status;
	}

	public void setStatus(ListingStatus status) {
		this.status = status;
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

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public User getHost() {
		return host;
	}

	public void setHost(User host) {
		this.host = host;
	}

	public List<Booking> getBookings() {
		return bookings;
	}

	public void setBookings(List<Booking> bookings) {
		this.bookings = bookings;
	}

	public Listing() {
		super();
	}

	@Override
	public String toString() {
		return "Listing [id=" + id + ", title=" + title + ", description=" + description + ", location=" + location
				+ ", pricePerNight=" + pricePerNight + ", imageUrl=" + imageUrl + ", createdAt=" + createdAt + ", host="
				+ host + ", bookings=" + bookings + "]";
	}

}



