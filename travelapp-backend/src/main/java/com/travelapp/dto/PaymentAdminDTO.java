package com.travelapp.dto;

public class PaymentAdminDTO {

    private Long id;
    private Long bookingId;
    private String userName;
    private String hotelTitle;  
    private Double amount;
    private String status;

    public PaymentAdminDTO(Long id, Long bookingId, String userName, String hotelTitle, Double amount, String status) {
        this.id = id;
        this.bookingId = bookingId;
        this.userName = userName;
        this.hotelTitle = hotelTitle;
        this.amount = amount;
        this.status = status;
    }

    public Long getId() { return id; }
    public Long getBookingId() { return bookingId; }
    public String getUserName() { return userName; }
    public String getHotelTitle() { return hotelTitle; }
    public Double getAmount() { return amount; }
    public String getStatus() { return status; }
}
