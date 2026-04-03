package com.travelapp.dto;

public class HostProfileDTO {

    private String name;
    private String email;
    private Long totalListings;
    private Long totalBookings;
    private Double totalRevenue;

    public HostProfileDTO(String name, String email, Long totalListings, Long totalBookings, Double totalRevenue) {
        this.name = name;
        this.email = email;
        this.totalListings = totalListings;
        this.totalBookings = totalBookings;
        this.totalRevenue = totalRevenue;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public Long getTotalListings() { return totalListings; }
    public Long getTotalBookings() { return totalBookings; }
    public Double getTotalRevenue() { return totalRevenue; }
}
