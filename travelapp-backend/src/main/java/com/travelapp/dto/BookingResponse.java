package com.travelapp.dto;

import java.time.LocalDate;
import com.travelapp.entity.BookingStatus;

public class BookingResponse {

    private Long id;
    private String listingTitle;
    private String image;
    private LocalDate checkIn;
    private LocalDate checkOut;
    private Double totalPrice;
    private BookingStatus status;
    private boolean paymentDone;

    public BookingResponse(Long id, String listingTitle, String image,
                           LocalDate checkIn, LocalDate checkOut,
                           Double totalPrice, BookingStatus status,
                           boolean paymentDone) {

        this.id = id;
        this.listingTitle = listingTitle;
        this.image = image;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.totalPrice = totalPrice;
        this.status = status;
        this.paymentDone = paymentDone;
    }

    public BookingResponse() {}

    public Long getId() {
        return id;
    }

    public String getListingTitle() {
        return listingTitle;
    }

    public String getImage() {
        return image;
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public LocalDate getCheckOut() {
        return checkOut;
    }

    public Double getTotalPrice() {
        return totalPrice;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public boolean isPaymentDone() {
        return paymentDone;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setListingTitle(String listingTitle) {
        this.listingTitle = listingTitle;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public void setCheckIn(LocalDate checkIn) {
        this.checkIn = checkIn;
    }

    public void setCheckOut(LocalDate checkOut) {
        this.checkOut = checkOut;
    }

    public void setTotalPrice(Double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }

    public void setPaymentDone(boolean paymentDone) {
        this.paymentDone = paymentDone;
    }
}
