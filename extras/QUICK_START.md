# QUICK START GUIDE

## Prerequisites
- Java 11+
- JavaFX 11+
- IDE: IntelliJ, Eclipse, or NetBeans (or command line)

## Build & Run Instructions

### Option 1: Using IDE (Recommended)

**IntelliJ IDEA**:
1. Open project folder
2. Project Settings → Modules → Add JavaFX Library
3. Run → Edit Configurations
4. Add VM options: `--module-path /path/to/javafx/lib --add-modules javafx.controls,javafx.fxml`
5. Run HotelManagementApp.java

**Eclipse**:
1. Create Java Project
2. Add project files to src/
3. Build Path → Add Library → JavaFX Library
4. Run As → Java Application → HotelManagementApp.java

### Option 2: Command Line (Windows PowerShell)

**Compile**:
```powershell
$JAVAFX_PATH="C:\path\to\javafx-sdk" 
$SOURCES = Get-ChildItem .\src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac --module-path "$JAVAFX_PATH\lib" --add-modules javafx.controls,javafx.fxml -d .\bin $SOURCES
```

**Run**:
```powershell
java --module-path "$JAVAFX_PATH\lib" --add-modules javafx.controls,javafx.fxml -cp .\bin Week9.HotelManagementApp
```

## First Time Setup

1. **Application starts** → Creates sample 10 rooms
2. **CSV files created** in `data/` folder:
   - rooms.csv
   - bookings.csv
3. **Sample data loaded** automatically

## Testing Workflow

1. **Test Room Management**:
   - Add a few rooms with different types
   - Verify they appear in the table
   - Check colors on Status Board

2. **Test Booking**:
   - Select an available room from dropdown
   - Enter guest name and dates
   - Click "Book Room"
   - Verify room status changes to RED on Status Board

3. **Test Checkout**:
   - Select a booking from Active Bookings table
   - Click "Checkout"
   - Verify room becomes GREEN again

4. **Test Real-Time Updates**:
   - Status Board auto-refreshes every 5 seconds
   - Look for last updated timestamp

5. **Test Persistence**:
   - Add some bookings
   - Close the application
   - Reopen - data should still be there

## Troubleshooting

**Issue**: Class not found while running
- **Fix**: Use `Week9.HotelManagementApp` as the main class and run from project root

**Issue**: JavaFX components not showing
- **Fix**: Check JavaFX library is added to module path

**Issue**: No sample rooms on startup
- **Fix**: Check `data/` folder exists and is accessible

**Issue**: CSV files not created
- **Fix**: Ensure `data/` directory has write permissions

## File Summary

| File | Week | Lines | Purpose |
|------|------|-------|---------|
| Room.java | 1 | 60 | Core domain class |
| Booking.java | 1 | 70 | Booking domain |
| RoomType.java | 2 | 25 | Enum type safety |
| Container.java | 7 | 30 | Generic container |
| DataStore.java | 8 | 90 | Collections mgmt |
| BookingManager.java | 4 | 60 | Sync booking logic |
| FileHandling.java | 5 | 90 | I/O file handling |
| SerializationUtil.java | 6 | 50 | Binary serialization |
| AvailabilityUpdater.java | 3 | 40 | Threading updates |
| HotelManagementApp.java | 9 | 70 | JavaFX main app |
| UIController.java | 9 | 380 | UI logic & tabs |

**Total**: ~900 lines of code

## Key Features to Demonstrate

✅ Real-time color-coded room availability
✅ Thread-safe concurrent bookings
✅ Data persistence across sessions
✅ Professional three-tab interface
✅ Type-safe collections and generics
✅ Synchronized operations for multi-user safety
