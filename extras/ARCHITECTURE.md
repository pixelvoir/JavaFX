# ARCHITECTURE & FLOW DIAGRAM

## System Architecture

```
┌─────────────────────────────────────────────────────────────────┐
│                     HOTEL MANAGEMENT SYSTEM                      │
├─────────────────────────────────────────────────────────────────┤
│                                                                   │
│  ┌──────────────────┐         ┌──────────────────────────────┐  │
│  │   UI LAYER       │         │   JAVAFX APPLICATION         │  │
│  │  (Week 9)        │────────▶│   HotelManagementApp.java    │  │
│  │                  │         │   UIController.java          │  │
│  └──────────────────┘         └──────────────────────────────┘  │
│                                           │                      │
│                                           ▼                      │
│                      ┌────────────────────────────────┐          │
│                      │   SERVICE LAYER (Business)     │          │
│                      │   - BookingManager (Sync)      │ Week 4   │
│                      │   - DataPersistence (I/O)      │ Week 5   │
│                      │   - SerializationUtil          │ Week 6   │
│                      └────────────────────────────────┘          │
│                                           │                      │
│                       ┌───────────────────┴───────────────────┐  │
│                       ▼                                       ▼  │
│          ┌──────────────────────┐          ┌──────────────────┐ │
│          │   DATA LAYER         │          │ THREADING LAYER  │ │
│          │                      │          │                  │ │
│          │ DataStore.java       │          │ AvailabilityUp-  │ │
│          │ (Collections)        │          │ dater.java       │ │
│          │ Week 8               │          │ (Week 3)         │ │
│          │                      │          │                  │ │
│          │ - ArrayList<Room>    │          │ Updates every    │ │
│          │ - ArrayList<Booking> │          │ 5 seconds:       │ │
│          │ - HashMap<Int,Room>  │          │ - Refreshes UI   │ │
│          │ - Iterator pattern   │          │ - Real-time      │ │
│          └──────────────────────┘          └──────────────────┘ │
│                       │                                          │
└───────────────────────┼──────────────────────────────────────────┘
                        │
                        ▼
    ┌───────────────────────────────────┐
    │      DOMAIN MODELS (Week 1)       │
    │                                   │
    │  ┌─────────────┐   ┌───────────┐  │
    │  │   Room      │   │  Booking  │  │
    │  ├─────────────┤   ├───────────┤  │
    │  │ - roomNo    │   │ - bookingId│ │
    │  │ - type      │   │ - roomNo  │  │
    │  │ - price     │   │ - guestName│ │
    │  │ - available │   │ - checkIn │  │
    │  │ - occupiedBy│   │ - checkOut│  │
    │  └─────────────┘   │ - status  │  │
    │                    └───────────┘  │
    │     Enum: RoomType (Week 2)       │
    │     - SINGLE, DOUBLE, DELUXE, ..  │
    └───────────────────────────────────┘
                        │
                        ▼
    ┌───────────────────────────────────┐
    │   PERSISTENCE LAYER               │
    │                                   │
    │  CSV Files:                       │
    │  ├─ rooms.csv                     │
    │  └─ bookings.csv                  │
    │                                   │
    │  Binary Backup:                   │
    │  └─ *.dat (Serialization)         │
    └───────────────────────────────────┘
```

---

## Data Flow Diagram

```
┌─────────────────────────────────────────────────────────────┐
│                   USER INTERACTIONS                         │
└─────────────────────────────────────────────────────────────┘
                            │
        ┌───────────┬───────┴────────┬────────────┐
        │           │                │            │
        ▼           ▼                ▼            ▼
    Add Room   Book Room      Checkout       View Status
        │           │                │            │
        ▼           ▼                ▼            ▼
    ┌─────────────────────────────────────────────────┐
    │         UICONTROLLER.JAVA (Week 9)              │
    │                                                 │
    │ handleAddRoom()                                 │
    │ handleBookRoom()     ←── Thread-Safe (Week 4)   │
    │ handleCheckout()                                │
    │ refreshStatusBoard() ←── Real-Time (Week 3)     │
    └─────────────────────────────────────────────────┘
                        │
                        ▼
            ┌───────────────────────┐
            │  SERVICES LAYER       │
            │                       │
            │ BookingManager        │ (Sync operations)
            │ DataPersistence       │ (File I/O)
            │ SerializationUtil     │ (Binary backup)
            └───────────────────────┘
                        │
        ┌───────────────┼───────────────┐
        │               │               │
        ▼               ▼               ▼
    ┌────────┐  ┌──────────────┐  ┌──────────┐
    │DataStore    FileWriter    FileReader  │
    │(RAM)        (CSV Out)     (CSV In)    │
    └────────┘  └──────────────┘  └──────────┘
        │               │               │
        ▼               ▼               ▼
    Collections  rooms.csv       [On Startup]
    ArrayList    bookings.csv
    HashMap
    Iterator
```

---

## Week Integration Map

```
WEEK 1: OOP
├─ Room.java (Encapsulation, Getters/Setters)
└─ Booking.java (Domain Model, Validation)
    ↓
WEEK 2: ENUMS
├─ RoomType.java (Type Safety)
    ↓
WEEK 3: THREADING
├─ AvailabilityUpdater.java (Real-time updates)
    ↓
WEEK 4: SYNCHRONIZATION
├─ BookingManager.java (Thread-safe booking)
    ↓
WEEK 5: I/O STREAMS
├─ DataPersistence.java (CSV file operations)
    ↓
WEEK 6: SERIALIZATION
├─ SerializationUtil.java (Binary backup)
    ↓
WEEK 7: GENERICS
├─ Container<T>.java (Type-safe container)
    ↓
WEEK 8: COLLECTIONS
├─ DataStore.java (ArrayList, HashMap, Iterator)
    ↓
WEEK 9: JAVAFX
├─ HotelManagementApp.java (Main application)
└─ UIController.java (UI Logic + 3 Tabs)
```

---

## UI Tab Architecture

```
┌─────────────────────────────────────────────────────┐
│              TABPANE (TabPane)                      │
├─────────────────────────────────────────────────────┤
│                                                     │
│  TAB 1: ROOM MANAGEMENT                             │
│  ├─ GridPane: Add Room Form                         │
│  │   ├─ TextField: Room No                          │
│  │   ├─ ComboBox: Room Type (RoomType enum)         │
│  │   ├─ TextField: Price                           │
│  │   └─ Button: Add Room                           │
│  │       └─→ handleAddRoom()                        │
│  │           └─→ DataStore.addRoom()               │
│  │               └─→ refreshRoomTable()            │
│  │                   └─→ Display in TableView      │
│  └─ TableView: All Rooms                           │
│      ├─ Column: Room No                            │
│      ├─ Column: Type                               │
│      ├─ Column: Price                              │
│      └─ Column: Available                          │
│                                                     │
│  ───────────────────────────────────────────────    │
│                                                     │
│  TAB 2: BOOKING MANAGEMENT                          │
│  ├─ GridPane: Book Room Form                        │
│  │   ├─ TextField: Guest Name                      │
│  │   ├─ ComboBox: Available Rooms (filtered)       │
│  │   ├─ DatePicker: Check-In                       │
│  │   ├─ DatePicker: Check-Out                      │
│  │   └─ Button: Book Room                          │
│  │       └─→ handleBookRoom()                       │
│  │           └─→ BookingManager.bookRoom()          │
│  │               (SYNCHRONIZED)                    │
│  │               └─→ refreshBookingTable()         │
│  └─ TableView: Active Bookings                     │
│      ├─ Column: Booking ID                         │
│      ├─ Column: Room No                            │
│      ├─ Column: Guest Name                         │
│      ├─ Column: Check-In                           │
│      ├─ Column: Check-Out                          │
│      └─ Column: Status                             │
│                                                     │
│  ───────────────────────────────────────────────    │
│                                                     │
│  TAB 3: REAL-TIME STATUS BOARD ⭐                   │
│  ├─ GridPane: Room Tiles (2x5 grid)               │
│  │   ├─ VBox: Room Tile #101                      │
│  │   │   ├─ Label: Room 101 [BOLD]                 │
│  │   │   ├─ Label: Room Type                       │
│  │   │   ├─ Label: STATUS [GREEN/RED]              │
│  │   │   ├─ Label: Guest Name (if occupied)        │
│  │   │   └─ Label: Price                           │
│  │   │   └─→ Color: Based on availability         │
│  │   │       🟢 Green = Available                   │
│  │   │       🔴 Red = Occupied                      │
│  │   │       🟡 Yellow = Maintenance                │
│  │   └─ VBox: Room Tile #102 ...                  │
│  │       Auto-updates every 5 seconds              │
│  │       (AvailabilityUpdater Thread)              │
│  └─ Label: Last Updated [HH:MM:SS]                │
│                                                     │
└─────────────────────────────────────────────────────┘
```

---

## Threading Model

```
MAIN THREAD (JavaFX)
│
├─ HotelManagementApp.start()
│   ├─ creates DataStore
│   ├─ loads rooms.csv
│   ├─ loads bookings.csv
│   ├─ creates UIController
│   └─ startAvailabilityUpdater()
│       │
│       └─ BACKGROUND THREAD (Daemon)
│           │
│           ├─ AvailabilityUpdater.run()
│           │   │
│           │   └─ Loop:
│           │       ├─ sleep(5000)
│           │       ├─ simulateStatusChanges()
│           │       └─ callback.accept(null)
│           │           │
│           │           └─ Platform.runLater()
│           │               │
│           │               └─ Main Thread: refreshStatusBoard()
│           │                   └─ Update Color Tiles
│           │
│           └─ Repeats every 5 seconds...
│
└─ Event Handlers (Main Thread)
   ├─ handleAddRoom() → DataStore.addRoom() → refresh UI
   ├─ handleBookRoom() → BookingManager.bookRoom() (SYNC)
   ├─ handleCheckout() → BookingManager.checkout() (SYNC)
   └─ User clicks → Event fired → Handler executed
```

---

## Synchronization Model

```
Multiple Threads attempting to book rooms:

Thread A: bookRoom(101, "Guest A")           │    synchronized method
Thread B: bookRoom(101, "Guest B")           │    ONE thread at a time
Thread C: bookRoom(102, "Guest C")           │

Flow:
┌──────────────────────────────────────────────────────────┐
│ LOCK ACQUIRED (BookingManager monitor)                   │
│                                                          │
│ Thread A enters bookRoom(101, "Guest A")                 │
│   ├─ Check: Is room 101 available? YES                  │
│   ├─ Action: Set available = false                      │
│   ├─ Action: Set occupiedBy = "Guest A"                 │
│   └─ Releases LOCK                                       │
│                                                          │
│ Thread B enters bookRoom(101, "Guest B")                 │
│   ├─ Check: Is room 101 available? NO (locked by A)     │
│   ├─ Action: Return false (booking failed)              │
│   └─ Releases LOCK                                       │
│                                                          │
│ Thread C enters bookRoom(102, "Guest C")                 │
│   ├─ Check: Is room 102 available? YES                  │
│   ├─ Action: Set available = false                      │
│   ├─ Action: Set occupiedBy = "Guest C"                 │
│   └─ Releases LOCK                                       │
│                                                          │
└──────────────────────────────────────────────────────────┘

RESULT: No double-booking! Each room booked to exactly one guest.
```

---

## File Persistence Strategy

```
STARTUP:
┌─────────────┐
│ App Opens   │
└─────────────┘
      │
      ▼
┌─────────────────────────────────────┐
│ DataPersistence.loadRooms()         │
│   └─ Read "resources/rooms.csv"     │
│       ├─ Parse: "101,SINGLE,3000"  │
│       ├─ Create Room objects       │
│       └─ DataStore.addRoom()       │
└─────────────────────────────────────┘
      │
      ▼
┌─────────────────────────────────────┐
│ DataPersistence.loadBookings()      │
│   └─ Read "resources/bookings.csv"  │
│       ├─ Parse: "1001,101,John..."  │
│       ├─ Create Booking objects     │
│       └─ DataStore.addBooking()     │
└─────────────────────────────────────┘
      │
      ▼
┌─────────────┐
│ App Running │
└─────────────┘


RUNTIME:
┌─────────────────────────────┐
│ User adds room              │
│ Room obj created            │
│ DataStore updated (RAM)     │
│ UI refreshed                │
└─────────────────────────────┘


SHUTDOWN:
┌──────────────────────────────────┐
│ primaryStage.setOnCloseRequest() │
│   ├─ DataPersistence.saveRooms() │
│   │   └─ Write to "rooms.csv"    │
│   └─ DataPersistence.bookings()  │
│       └─ Write to "bookings.csv" │
└──────────────────────────────────┘
      │
      ▼
┌──────────────────────────────────┐
│ SerializationUtil.serialize()    │
│   └─ Optional binary backup      │
└──────────────────────────────────┘
      │
      ▼
┌─────────────┐
│ App Closed  │
│ Data Saved  │
└─────────────┘
```

---

## Collections Structure

```
DataStore (Singleton Pattern):
│
├─ ArrayList<Room> rooms
│   ├─ Room[0]: {roomNo:101, type:SINGLE, available:true}
│   ├─ Room[1]: {roomNo:102, type:DOUBLE, available:false}
│   └─ Room[...]: {roomNo:..., type:..., ...}
│
├─ HashMap<Integer, Room> roomMap
│   ├─ Key: 101 → Value: Room object
│   ├─ Key: 102 → Value: Room object
│   └─ Key: ... → Value: Room object
│   (Fast O(1) lookup by room number)
│
└─ ArrayList<Booking> bookings
    ├─ Booking[0]: {bookingId:1001, roomNo:101, guestName:"John", ...}
    ├─ Booking[1]: {bookingId:1002, roomNo:102, guestName:"Jane", ...}
    └─ Booking[...]: {...}

Iterator pattern for iteration:
Iterator<Booking> it = bookings.iterator();
while(it.hasNext()) {
    Booking b = it.next();
    // Process booking
}
```

---

## To Run This Architecture

```powershell
# 1. Compile
javac --module-path $JAVAFX\lib -d bin `
      src/**/*.java

# 2. Run
java --module-path $JAVAFX\lib `
     -m HotelManagementSystem/ui.HotelManagementApp

# 3. This launches:
#    ├─ Creates DataStore singleton
#    ├─ Loads CSV files
#    ├─ Creates 3 tabs
#    ├─ Starts background updater thread
#    └─ Displays GUI
```

---

**Complete Architecture Ready for Deployment** ✅
