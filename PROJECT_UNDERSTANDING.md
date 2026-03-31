# Hotel Management System - Project Understanding Guide

## 1. Code Structure and Responsibilities

The project is organized into 10 Java files, and each file has a clear responsibility.

### 1. [src/main/java/com/hotelmanagement/HotelManagementApp.java](src/main/java/com/hotelmanagement/HotelManagementApp.java)
- Main JavaFX entry point.
- Initializes application state.
- Loads room and booking data at startup.
- Starts the real-time updater thread.
- Saves data before application shutdown.

Lab concepts used:
- JavaFX application lifecycle
- Startup/shutdown resource handling
- Integration with persistence layer

### 2. [src/main/java/com/hotelmanagement/UIController.java](src/main/java/com/hotelmanagement/UIController.java)
- Central controller for complete UI behavior.
- Creates all tabs, forms, tables, dialogs, and status tiles.
- Handles user actions for room operations, booking, checkout, DND, and housekeeping flow.

Lab concepts used:
- Event-driven programming
- JavaFX controls and layout containers
- UI-state synchronization with model data

### 3. [src/main/java/com/hotelmanagement/DataStore.java](src/main/java/com/hotelmanagement/DataStore.java)
- In-memory data storage for rooms and bookings.
- Provides CRUD-style methods.
- Supports quick room lookup through map-based indexing.

Lab concepts used:
- Singleton pattern
- Collections (ArrayList, HashMap)
- Data management layer design

### 4. [src/main/java/com/hotelmanagement/BookingManager.java](src/main/java/com/hotelmanagement/BookingManager.java)
- Executes booking and checkout workflows.
- Updates both booking state and room occupancy state.
- Clears service flags during checkout.

Lab concepts used:
- Synchronization using synchronized methods
- Thread-safe business transactions

### 5. [src/main/java/com/hotelmanagement/AvailabilityUpdater.java](src/main/java/com/hotelmanagement/AvailabilityUpdater.java)
- Background Runnable for periodic status refresh.
- Triggers callback every few seconds.

Lab concepts used:
- Threading (Runnable)
- Periodic task execution
- Safe stop mechanism with volatile flag

### 6. [src/main/java/com/hotelmanagement/FileHandling.java](src/main/java/com/hotelmanagement/FileHandling.java)
- Loads and saves room/booking data as CSV.
- Handles basic file-related exceptions.

Lab concepts used:
- File handling (BufferedReader, FileWriter)
- CSV-based persistence
- Exception handling

### 7. [src/main/java/com/hotelmanagement/RoomType.java](src/main/java/com/hotelmanagement/RoomType.java)
- Defines room categories and user-facing descriptions.

Lab concepts used:
- ENUMS

### 8. [src/main/java/com/hotelmanagement/Room.java](src/main/java/com/hotelmanagement/Room.java)
- Model class for room attributes.
- Stores occupancy, DND, housekeeping, and latest service state.

Lab concepts used:
- OOP model design
- Encapsulation through getters/setters

### 9. [src/main/java/com/hotelmanagement/Booking.java](src/main/java/com/hotelmanagement/Booking.java)
- Model class for booking details.
- Stores booking id, room, guest, dates, and status.

Lab concepts used:
- OOP model design
- LocalDate usage
- Static counter for ID generation

### 10. [src/main/java/com/hotelmanagement/Billing.java](src/main/java/com/hotelmanagement/Billing.java)
- Performs bill calculation for rent, tax, add-ons, service charge, and total amount.
- Builds formatted billing summary text.

Lab concepts used:
- Business-rule implementation
- Map-based tax configuration
- Date difference calculations

## 2. Application Features by Tab

### A. Room Management Tab
Main features:
- Add room and delete room
- Validation for room number and price limits
- Room type selection using dropdown
- Room list display in table

UI elements used:
- TextField
- ComboBox (room types)
- Buttons (add/delete)
- TableView (room listing)

Constraints implemented:
- Room number must be 101 to 999
- Price must be INR 3000 to INR 10000
- Occupied rooms cannot be deleted

### B. Booking Management Tab
Main features:
- Create booking with guest and room details
- Select dates using DatePicker
- Optional add-ons (breakfast, extra bed, minibar)
- Inline billing section with payment options

UI elements used:
- DatePicker
- ComboBox (available room)
- CheckBox (add-ons)
- TextArea (billing summary)
- ComboBox (payment method)
- Action buttons for billing flow

### C. Guest Management Tab
Main features:
- View active guest bookings
- Toggle DND per room
- Request housekeeping
- Mark room as cleaned
- Checkout guest

UI elements used:
- TableView for active guests
- Embedded CheckBox for DND toggle
- Service action buttons
- Housekeeping status column (None, Requested, Cleaned)

### D. Room Status Tab
Main features:
- Real-time visual board of all rooms
- Shows availability, service flags, and occupant details
- Reflects DND and housekeeping states

UI elements used:
- GridPane tile board inside ScrollPane
- Color-coded room tiles
- Dynamic labels per room

Thread behavior:
- Background updater thread refreshes status periodically
- Booking and checkout are synchronized for safe concurrent updates

## 3. Lab Concepts Mapping Summary

- ENUMS: [src/main/java/com/hotelmanagement/RoomType.java](src/main/java/com/hotelmanagement/RoomType.java)
- Threads: [src/main/java/com/hotelmanagement/AvailabilityUpdater.java](src/main/java/com/hotelmanagement/AvailabilityUpdater.java)
- Synchronisation: [src/main/java/com/hotelmanagement/BookingManager.java](src/main/java/com/hotelmanagement/BookingManager.java)
- File Handling and Persistence: [src/main/java/com/hotelmanagement/FileHandling.java](src/main/java/com/hotelmanagement/FileHandling.java)
- OOP Data Models: [src/main/java/com/hotelmanagement/Room.java](src/main/java/com/hotelmanagement/Room.java), [src/main/java/com/hotelmanagement/Booking.java](src/main/java/com/hotelmanagement/Booking.java), [src/main/java/com/hotelmanagement/Billing.java](src/main/java/com/hotelmanagement/Billing.java)
- UI Programming with JavaFX: [src/main/java/com/hotelmanagement/UIController.java](src/main/java/com/hotelmanagement/UIController.java), [src/main/java/com/hotelmanagement/HotelManagementApp.java](src/main/java/com/hotelmanagement/HotelManagementApp.java)
