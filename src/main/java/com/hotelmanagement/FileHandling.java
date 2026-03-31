package com.hotelmanagement;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class FileHandling {
    private static final String ROOMS_FILE = "data/rooms.csv";
    private static final String BOOKINGS_FILE = "data/bookings.csv";

    public static void loadRooms(DataStore dataStore) {
        try (BufferedReader br = new BufferedReader(new FileReader(ROOMS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 4) {
                    int roomNo = Integer.parseInt(parts[0]);
                    RoomType type = RoomType.valueOf(parts[1]);
                    double price = Double.parseDouble(parts[2]);
                    boolean available = Boolean.parseBoolean(parts[3]);

                    Room room = new Room(roomNo, type, price);
                    room.setAvailable(available);
                    if (parts.length > 4 && !parts[4].equals("null")) {
                        room.setOccupiedBy(parts[4]);
                    }
                    dataStore.addRoom(room);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Rooms file not found. Starting with empty rooms.");
        } catch (IOException e) {
            System.out.println("Error reading rooms file: " + e.getMessage());
        }
    }

    public static void saveRooms(DataStore dataStore) {
        try (FileWriter fw = new FileWriter(ROOMS_FILE)) {
            ArrayList<Room> rooms = dataStore.getAllRooms();
            for (Room room : rooms) {
                fw.write(room.getRoomNo() + "," +
                        room.getType() + "," +
                        room.getPrice() + "," +
                        room.isAvailable() + "," +
                        (room.getOccupiedBy() != null ? room.getOccupiedBy() : "null") + "\n");
            }
        } catch (IOException e) {
            System.out.println("Error writing rooms file: " + e.getMessage());
        }
    }

    public static void loadBookings(DataStore dataStore) {
        try (BufferedReader br = new BufferedReader(new FileReader(BOOKINGS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 6) {
                    int bookingId = Integer.parseInt(parts[0]);
                    int roomNo = Integer.parseInt(parts[1]);
                    String guestName = parts[2];
                    LocalDate checkIn = LocalDate.parse(parts[3]);
                    LocalDate checkOut = LocalDate.parse(parts[4]);
                    String status = parts[5];

                    Booking booking = new Booking(roomNo, guestName, checkIn, checkOut);
                    booking.setStatus(status);
                    dataStore.addBooking(booking);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Bookings file not found. Starting with no bookings.");
        } catch (IOException e) {
            System.out.println("Error reading bookings file: " + e.getMessage());
        }
    }

    public static void saveBookings(DataStore dataStore) {
        try (FileWriter fw = new FileWriter(BOOKINGS_FILE)) {
            ArrayList<Booking> bookings = dataStore.getAllBookings();
            for (Booking booking : bookings) {
                fw.write(booking.getBookingId() + "," +
                        booking.getRoomNo() + "," +
                        booking.getGuestName() + "," +
                        booking.getCheckInDate() + "," +
                        booking.getCheckOutDate() + "," +
                        booking.getStatus() + "\n");
            }
        } catch (IOException e) {
            System.out.println("Error writing bookings file: " + e.getMessage());
        }
    }
}
