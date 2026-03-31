package com.hotelmanagement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.function.Function;


public class DataStore {
    private static DataStore instance;

    private ArrayList<Room> rooms;
    private ArrayList<Booking> bookings;
    private HashMap<Integer, Room> roomMap;

    private DataStore() {
        rooms = new ArrayList<>();
        bookings = new ArrayList<>();
        roomMap = new HashMap<>();
    }

    public static DataStore getInstance() {
        if (instance == null) {
            instance = new DataStore();
        }
        return instance;
    }

    
    public void addRoom(Room room) {
        upsertById(rooms, room, Room::getRoomNo);
        roomMap.put(room.getRoomNo(), room);
    }

    public Room getRoomByNo(int roomNo) {
        return roomMap.get(roomNo);
    }

    public ArrayList<Room> getAllRooms() {
        return new ArrayList<>(rooms);
    }

    public void updateRoom(Room room) {
        upsertById(rooms, room, Room::getRoomNo);
        roomMap.put(room.getRoomNo(), room);
    }

    public void removeRoom(Room room) {
        removeById(rooms, room.getRoomNo(), Room::getRoomNo);
        roomMap.remove(room.getRoomNo());
    }

    
    public void addBooking(Booking booking) {
        upsertById(bookings, booking, Booking::getBookingId);
    }

    public Booking getBookingById(int bookingId) {
        return findById(bookings, bookingId, Booking::getBookingId);
    }

    public ArrayList<Booking> getAllBookings() {
        return new ArrayList<>(bookings);
    }

    public void updateBooking(Booking booking) {
        upsertById(bookings, booking, Booking::getBookingId);
    }

    public void removeBooking(Booking booking) {
        removeById(bookings, booking.getBookingId(), Booking::getBookingId);
    }

    
    public ArrayList<Booking> getActiveBookings() {
        ArrayList<Booking> active = new ArrayList<>();
        Iterator<Booking> iterator = bookings.iterator();
        while (iterator.hasNext()) {
            Booking b = iterator.next();
            if (!b.getStatus().equals("CHECKED_OUT")) {
                active.add(b);
            }
        }
        return active;
    }

    
    public boolean isRoomAvailable(int roomNo) {
        Room room = getRoomByNo(roomNo);
        return room != null && room.isAvailable();
    }

    private <T> void upsertById(ArrayList<T> list, T item, Function<T, Integer> idExtractor) {
        int id = idExtractor.apply(item);
        int existingIndex = findIndexById(list, id, idExtractor);
        if (existingIndex >= 0) {
            list.set(existingIndex, item);
        } else {
            list.add(item);
        }
    }

    private <T> T findById(ArrayList<T> list, int id, Function<T, Integer> idExtractor) {
        int index = findIndexById(list, id, idExtractor);
        return index >= 0 ? list.get(index) : null;
    }

    private <T> void removeById(ArrayList<T> list, int id, Function<T, Integer> idExtractor) {
        int index = findIndexById(list, id, idExtractor);
        if (index >= 0) {
            list.remove(index);
        }
    }

    private <T> int findIndexById(ArrayList<T> list, int id, Function<T, Integer> idExtractor) {
        for (int i = 0; i < list.size(); i++) {
            if (idExtractor.apply(list.get(i)) == id) {
                return i;
            }
        }
        return -1;
    }
}
