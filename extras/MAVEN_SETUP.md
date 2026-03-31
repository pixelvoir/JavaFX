# Hotel Management System - Maven Build Guide

## Project Structure (Maven Convention)

```
JavaFX/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/hotelmanagement/
│   │   │       ├── HotelManagementApp.java
│   │   │       ├── UIController.java
│   │   │       ├── Booking.java
│   │   │       ├── Room.java
│   │   │       ├── RoomType.java
│   │   │       ├── Billing.java
│   │   │       ├── BillingPopup.java
│   │   │       ├── BookingManager.java
│   │   │       ├── DataStore.java
│   │   │       ├── FileHandling.java
│   │   │       └── AvailabilityUpdater.java
│   │   └── resources/
│   │       └── styles/
│   │           └── theme.css
│   └── test/
│       └── java/ (optional for tests)
├── data/
│   ├── rooms.csv
│   └── bookings.csv
├── pom.xml
├── README.md
└── .gitignore
```

## Building with Maven

### Prerequisites
- JDK 21 or higher installed
- Maven 3.8.1 or higher installed

### Build Commands

#### 1. Clean and Compile
```bash
mvn clean compile
```

#### 2. Run Application
```bash
mvn javafx:run
```

#### 3. Package as JAR
```bash
mvn clean package
```
This creates a shaded JAR in `target/` directory that can be run with:
```bash
java -jar target/hotel-management-app-1.0-FINAL.jar
```

#### 4. Quick Test (Compile only)
```bash
mvn compile
```

### Key Maven Configuration

- **Compiler Target**: Java 21
- **JavaFX Version**: 21.0.10
- **Main Class**: `com.hotelmanagement.HotelManagementApp`
- **Build Plugin**: Maven JavaFX Plugin for easy running

### Dependencies

The `pom.xml` includes:
- `javafx-controls` - UI components
- `javafx-fxml` - Layout support
- `javafx-graphics` - Graphics rendering
- `junit` - Testing (optional)

### IDE Integration

**IntelliJ IDEA**:
1. Open the project folder
2. Maven should auto-detect `pom.xml`
3. Right-click project → Maven → Reload Projects

**VS Code**:
1. Install "Maven for Java" extension
2. Open terminal and run `mvn clean compile`

### Troubleshooting

If `mvn` command not found:
- Add Maven to system PATH
- On Windows: `C:\apache-maven-x.x.x\bin`

If build fails with "Cannot find module javafx":
- Ensure Java 21 is installed: `java -version`
- Runtime Java version must match compiler target
- Run: `mvn clean install`

## Red Velvet Theme

The application uses a red velvet color scheme:
- Base: Deep wine red (#3d2e2e)
- Accent: Soft red (#8b5a5a)
- Text: Beige (#f5e6d3)
- Highlight: Muted gold (#c9a069)

Theme CSS is located at: `src/main/resources/styles/theme.css`

## Running from Command Line

```bash
# Clean build and run
mvn clean javafx:run

# Or after building
cd target
java -jar hotel-management-app-1.0-FINAL.jar
```

## Features Implemented

✅ Maven project structure  
✅ Red velvet UI theme  
✅ Billing management with add-ons (Breakfast, Extra Bed, Minibar)  
✅ Room-type specific taxes (Deluxe Room Tax, Suite Luxury Tax)  
✅ Payment method selection (Cash, UPI, Credit/Debit, Bank Transfer)  
✅ Room and booking management interface  
✅ Real-time room availability dashboard  
