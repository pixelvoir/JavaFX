package com.hotelmanagement;

import java.time.LocalDate;

public class BookingManager {
    private DataStore dataStore;

    public BookingManager(DataStore dataStore) {
        this.dataStore = dataStore;
    }

    public synchronized boolean bookRoom(int roomNo, String guestName, LocalDate checkIn, LocalDate checkOut) {
        Room room = dataStore.getRoomByNo(roomNo);
        if (room == null || !room.isAvailable()) {
            return false;
        }

        Booking booking = new Booking(roomNo, guestName, checkIn, checkOut);
        dataStore.addBooking(booking);
        room.setAvailable(false);
        room.setOccupiedBy(guestName);
        dataStore.updateRoom(room);
        return true;
    }

    public synchronized boolean checkout(int bookingId) {
        Booking booking = dataStore.getBookingById(bookingId);
        if (booking == null) {
            return false;
        }

        booking.setStatus("CHECKED_OUT");
        dataStore.updateBooking(booking);
        Room room = dataStore.getRoomByNo(booking.getRoomNo());
        if (room != null) {
            room.setAvailable(true);
            room.setOccupiedBy(null);
            room.setHousekeeping(false);
            room.setLaundry(false);
            room.setDoNotDisturb(false);
            room.setLastService("None");
            dataStore.updateRoom(room);
        }

        return true;
    }
}
