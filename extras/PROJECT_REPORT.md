# OSDL Mini Project
# Hotel Management System Application
# Using JavaFX

**Name:** Harshith  
**Section:** CSE C Batch 1  
**Registration No.:** 240905198

---

## Abstract

This project presents a desktop-based Hotel Management System developed using JavaFX. The system covers core hotel operations such as room management, booking creation, billing with add-ons and taxes, guest service handling, and real-time room status monitoring. The implementation combines object-oriented design with practical laboratory concepts including enums, threads, synchronization, and file handling for data persistence.

## 1. Objectives

1. Build a functional hotel management application with an intuitive JavaFX interface.
2. Implement complete room and booking workflows for practical use.
3. Apply important Java lab concepts in one integrated mini project.
4. Provide data persistence using CSV-based file handling.
5. Display real-time room status updates through background threading.

## 2. Problem Statement

Manual hotel management is error-prone and inefficient when handling room allocation, guest check-in/check-out, and service tracking. The goal of this mini project is to create a simple but structured software solution that automates these operations and presents them in an easy-to-use tab-based interface.

## 3. Technology Stack

- Programming Language: Java
- UI Framework: JavaFX
- Build Tool: Maven
- Data Persistence: CSV files using Java I/O
- Date API: java.time (LocalDate, ChronoUnit)
- Concurrency: Java Threads with synchronized methods

## 4. System Overview

The application is organized around a central data store and a JavaFX controller-based UI.

- Data layer stores rooms and bookings in memory.
- Business layer processes booking and checkout operations safely.
- UI layer exposes all operations via dedicated tabs.
- Persistence layer loads and saves state using CSV files.
- Background updater refreshes room status periodically.

## 5. Project Modules and File Roles

### 5.1 Main Application Module
- [src/main/java/com/hotelmanagement/HotelManagementApp.java](src/main/java/com/hotelmanagement/HotelManagementApp.java)
- Initializes app, loads data, creates scene, starts updater thread, saves data on close.

### 5.2 User Interface Module
- [src/main/java/com/hotelmanagement/UIController.java](src/main/java/com/hotelmanagement/UIController.java)
- Implements all tab UIs, forms, tables, action handlers, and status tile rendering.

### 5.3 Data Management Module
- [src/main/java/com/hotelmanagement/DataStore.java](src/main/java/com/hotelmanagement/DataStore.java)
- Singleton in-memory repository for rooms and bookings with helper methods.

### 5.4 Booking Operations Module
- [src/main/java/com/hotelmanagement/BookingManager.java](src/main/java/com/hotelmanagement/BookingManager.java)
- Handles book and checkout transactions with synchronization.

### 5.5 Real-Time Update Module
- [src/main/java/com/hotelmanagement/AvailabilityUpdater.java](src/main/java/com/hotelmanagement/AvailabilityUpdater.java)
- Runnable-based periodic callback updater for room status refresh.

### 5.6 Persistence Module
- [src/main/java/com/hotelmanagement/FileHandling.java](src/main/java/com/hotelmanagement/FileHandling.java)
- CSV loading and saving for rooms and bookings.

### 5.7 Domain Model Modules
- [src/main/java/com/hotelmanagement/RoomType.java](src/main/java/com/hotelmanagement/RoomType.java): enum of room categories.
- [src/main/java/com/hotelmanagement/Room.java](src/main/java/com/hotelmanagement/Room.java): room state model.
- [src/main/java/com/hotelmanagement/Booking.java](src/main/java/com/hotelmanagement/Booking.java): booking model.
- [src/main/java/com/hotelmanagement/Billing.java](src/main/java/com/hotelmanagement/Billing.java): billing and tax computations.

## 6. Feature Implementation by Tabs

### 6.1 Room Management
- Add room with room number constraints.
- Delete room with occupancy and active-booking safety checks.
- Room type selection through dropdown.
- Table display of all rooms and current status.

Validation used:
- Room number: 101 to 999
- Price: INR 3000 to INR 10000

### 6.2 Booking Management
- Create booking with guest and room selection.
- Date selection using DatePicker.
- Add-on selection through checkboxes.
- Inline billing summary generation.
- Payment options: Cash, Credit Card, Debit Card, Cheque.

Billing includes:
- Room rent by number of nights
- Room-type-specific tax
- Optional add-on charges
- Service charge and grand total

### 6.3 Guest Management
- Displays active bookings.
- DND toggle for guest rooms.
- Housekeeping service request flow.
- Mark cleaned action.
- Guest checkout action.

Service state shown as:
- None
- Requested
- Cleaned

### 6.4 Room Status
- Real-time tile board of room states.
- Color-coded availability and housekeeping visibility.
- Displays DND and guest occupancy details.
- Continuously refreshed using background thread callbacks.

## 7. Lab Concepts Demonstrated

1. ENUMS
- Implemented through room category definitions in [src/main/java/com/hotelmanagement/RoomType.java](src/main/java/com/hotelmanagement/RoomType.java).

2. Threads
- Implemented using Runnable and daemon thread in [src/main/java/com/hotelmanagement/AvailabilityUpdater.java](src/main/java/com/hotelmanagement/AvailabilityUpdater.java).

3. Synchronisation
- Implemented with synchronized methods in [src/main/java/com/hotelmanagement/BookingManager.java](src/main/java/com/hotelmanagement/BookingManager.java).

4. File Handling for Data Persistence
- CSV-based read/write using Java I/O in [src/main/java/com/hotelmanagement/FileHandling.java](src/main/java/com/hotelmanagement/FileHandling.java).

5. Object-Oriented Programming
- Class-based modeling and encapsulation in Room, Booking, and Billing classes.

6. JavaFX GUI Development
- Event-driven tabbed interface, forms, table views, and dynamic UI updates in [src/main/java/com/hotelmanagement/UIController.java](src/main/java/com/hotelmanagement/UIController.java).

## 8. Testing and Validation Summary

- Verified room constraints and duplicate checks in room creation.
- Verified booking flow, add-ons, and billing output generation.
- Verified checkout updates room availability for immediate rebooking.
- Verified DND and housekeeping status changes in both table and tile views.
- Verified data persistence on application close and restart.

## 9. Results

The final application successfully integrates room administration, booking workflow, guest service controls, billing, and real-time monitoring in one desktop system. The implemented modules work together cohesively and demonstrate practical use of core Java and JavaFX concepts expected in an OSDL mini project.

## 10. Conclusion

The project meets the target objectives by delivering a functional and concept-rich Hotel Management System with a clear modular architecture. It demonstrates practical implementation of enums, threading, synchronization, file handling, and GUI-driven user interaction. The application is suitable as a complete mini project submission and can be extended further with authentication, database integration, and advanced reporting.

## 11. Future Scope

1. Replace CSV persistence with relational database support.
2. Add role-based login for admin and staff users.
3. Add advanced analytics dashboard for occupancy and revenue.
4. Merge guest and status views into a unified card-based operations board.
5. Add invoice export (PDF) and printable reports.
