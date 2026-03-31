# Hotel Management System - Simplified Project Structure

## Overview
This version is organized by week folders to match the lab flow and keep explanation simple.

## Directory Structure
```
src/
├── Week1/
│   ├── Room.java
│   └── Booking.java
├── Week2/
│   └── RoomType.java
├── Week3/
│   └── AvailabilityUpdater.java
├── Week4/
│   └── BookingManager.java
├── Week5/
│   └── FileHandling.java
├── Week6/
│   └── SerializationUtil.java
├── Week7/
│   └── Container.java
├── Week8/
│   └── DataStore.java
└── Week9/
    ├── HotelManagementApp.java
    └── UIController.java

data/
├── rooms.csv
└── bookings.csv
```

## Week Mapping
- Week 1: OOP classes (`Room`, `Booking`)
- Week 2: Enum (`RoomType`)
- Week 3: Multithreading (`AvailabilityUpdater`)
- Week 4: Synchronization (`BookingManager`)
- Week 5: I/O Streams (`FileHandling`)
- Week 6: Serialization (`SerializationUtil`)
- Week 7: Generics (`Container<T>`)
- Week 8: Collections (`DataStore`)
- Week 9: JavaFX GUI (`HotelManagementApp`, `UIController`)

## Run Commands (No Module System)
Use these in PowerShell from project root.

```powershell
$JFX = "C:\path\to\javafx-sdk-21.0.10\lib"
$SOURCES = Get-ChildItem .\src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac --module-path "$JFX" --add-modules javafx.controls,javafx.fxml -d .\bin $SOURCES
java --module-path "$JFX" --add-modules javafx.controls,javafx.fxml -cp .\bin Week9.HotelManagementApp
```

## Notes
- Data files are now under `data/` instead of `resources/`.
- `module-info.java` was removed to avoid module complexity.
