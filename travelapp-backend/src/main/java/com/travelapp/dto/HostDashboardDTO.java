package com.travelapp.dto;

public class HostDashboardDTO {

    private Long totalListings;
    private Long totalBookings;
    private Long pendingBookings;
    private Double totalRevenue;

    public HostDashboardDTO(Long totalListings, Long totalBookings,
                            Long pendingBookings, Double totalRevenue) {
        this.totalListings = totalListings;
        this.totalBookings = totalBookings;
        this.pendingBookings = pendingBookings;
        this.totalRevenue = totalRevenue;
    }

    public Long getTotalListings() {
        return totalListings;
    }

    public Long getTotalBookings() {
        return totalBookings;
    }

    public Long getPendingBookings() {
        return pendingBookings;
    }

    public Double getTotalRevenue() {
        return totalRevenue;
    }
}
