package com.hotelmanagement;

import java.time.LocalDate;


public class Booking {
    private static int bookingCounter = 1000;

    private int bookingId;
    private int roomNo;
    private String guestName;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private String status; 

    
    public Booking(int roomNo, String guestName, LocalDate checkInDate, LocalDate checkOutDate) {
        this.bookingId = ++bookingCounter;
        this.roomNo = roomNo;
        this.guestName = guestName;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.status = "CONFIRMED";
    }

    
    public int getBookingId() {
        return bookingId;
    }

    public int getRoomNo() {
        return roomNo;
    }

    public void setRoomNo(int roomNo) {
        this.roomNo = roomNo;
    }

    public String getGuestName() {
        return guestName;
    }

    public void setGuestName(String guestName) {
        this.guestName = guestName;
    }

    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    public void setCheckInDate(LocalDate checkInDate) {
        this.checkInDate = checkInDate;
    }

    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    public void setCheckOutDate(LocalDate checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "bookingId=" + bookingId +
                ", roomNo=" + roomNo +
                ", guestName='" + guestName + '\'' +
                ", checkInDate=" + checkInDate +
                ", checkOutDate=" + checkOutDate +
                ", status='" + status + '\'' +
                '}';
    }
}
