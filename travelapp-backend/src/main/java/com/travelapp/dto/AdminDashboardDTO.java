package com.travelapp.dto;

public class AdminDashboardDTO {

    private long totalUsers;
    private long totalListings;
    private long totalBookings;
    private Double totalRevenue;

    public AdminDashboardDTO(long totalUsers,long totalListings,long totalBookings,Double totalRevenue){
        this.totalUsers = totalUsers;
        this.totalListings = totalListings;
        this.totalBookings = totalBookings;
        this.totalRevenue = totalRevenue;
    }

    public long getTotalUsers() {
        return totalUsers;
    }

    public long getTotalListings() {
        return totalListings;
    }

    public long getTotalBookings() {
        return totalBookings;
    }

    public Double getTotalRevenue() {
        return totalRevenue;
    }
}
