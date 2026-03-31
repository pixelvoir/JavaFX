package com.hotelmanagement;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;
import java.util.ArrayList;


public class UIController {
    private DataStore dataStore;
    private BookingManager bookingManager;
    private AvailabilityUpdater availabilityUpdater;
    private Thread updaterThread;

    
    private TableView<Room> roomTableView;
    private ComboBox<RoomType> roomTypeCombo;
    private TextField roomNoField;
    private TextField priceField;

    
    private TableView<Booking> bookingTableView;
    private ComboBox<Room> roomComboBox;
    private TextField guestNameField;
    private DatePicker checkInPicker;
    private DatePicker checkOutPicker;
    private CheckBox breakfastCheckBox;
    private CheckBox extraBedCheckBox;
    private CheckBox minibarCheckBox;
    
    private TextArea billingSummaryArea;
    private ComboBox<String> paymentMethodCombo;
    private VBox billingDisplayBox;
    
    private Room currentBillingRoom;
    private String currentBillingGuestName;
    private LocalDate currentBillingCheckIn;
    private LocalDate currentBillingCheckOut;
    private boolean currentBillingBreakfast;
    private boolean currentBillingExtraBed;
    private boolean currentBillingMinibar;
    private Billing currentBilling;
    
    private TableView<Booking> guestTableView;

    
    private GridPane statusGrid;

    public UIController(DataStore dataStore) {
        this.dataStore = dataStore;
        this.bookingManager = new BookingManager(dataStore);
    }

    public TabPane createTabPane() {
        TabPane tabPane = new TabPane();
        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        tabPane.setStyle("-fx-background-color: #36393a;");

        Tab roomTab = new Tab("🏨 Room Management", createRoomTab());
        Tab bookingTab = new Tab("📅 Booking Management", createBookingTab());
        Tab guestTab = new Tab("🛎 Guest Management", createGuestManagementTab());
        Tab statusTab = new Tab("📊 Rooms Status", createStatusBoardTab());

        roomTab.setStyle("-fx-text-fill: #f5e6d3;");
        bookingTab.setStyle("-fx-text-fill: #f5e6d3;");
        guestTab.setStyle("-fx-text-fill: #f5e6d3;");
        statusTab.setStyle("-fx-text-fill: #f5e6d3;");

        tabPane.getTabs().addAll(roomTab, bookingTab, guestTab, statusTab);
        return tabPane;
    }

    
    private VBox createRoomTab() {
        VBox mainBox = new VBox(12);
        mainBox.setPadding(new Insets(20));
        mainBox.setStyle("-fx-background-color: #36393a;");

        
        Label titleLabel = new Label("Room Management");
        titleLabel.setFont(new Font("Arial", 20));
        titleLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: #e8c4a0;");

        
        VBox formBox = createRoomFormSection();

        
        VBox tableBox = createRoomTableSection();

        mainBox.getChildren().addAll(titleLabel, formBox, new Separator(), tableBox);
        return mainBox;
    }

    private VBox createRoomFormSection() {
        VBox formBox = new VBox(10);
        formBox.setPadding(new Insets(15));
        formBox.setStyle("-fx-border-color: #8b5a5a; -fx-border-width: 1; -fx-background-color: #4a3a3a;");

        Label formLabel = new Label("Add New Room");
        formLabel.setStyle("-fx-text-fill: #e8c4a0; -fx-font-weight: bold; -fx-font-size: 14;");

        GridPane formGrid = new GridPane();
        formGrid.setHgap(12);
        formGrid.setVgap(10);

        Label roomNoLabel = new Label("Room No:");
        roomNoLabel.setStyle("-fx-text-fill: #f5e6d3;");
        roomNoField = new TextField();
        roomNoField.setPromptText("101-999");

        Label typeLabel = new Label("Room Type:");
        typeLabel.setStyle("-fx-text-fill: #f5e6d3;");
        roomTypeCombo = new ComboBox<>();
        roomTypeCombo.setItems(FXCollections.observableArrayList(RoomType.values()));

        Label priceLabel = new Label("Price per Night:");
        priceLabel.setStyle("-fx-text-fill: #f5e6d3;");
        priceField = new TextField();
        priceField.setPromptText("₹3000-₹10000");

        Button addBtn = new Button("Add Room");
        addBtn.setStyle("-fx-padding: 10; -fx-font-size: 12; -fx-font-weight: bold;");
        addBtn.setOnAction(e -> handleAddRoom());

        formGrid.add(roomNoLabel, 0, 0);
        formGrid.add(roomNoField, 1, 0);
        formGrid.add(typeLabel, 0, 1);
        formGrid.add(roomTypeCombo, 1, 1);
        formGrid.add(priceLabel, 0, 2);
        formGrid.add(priceField, 1, 2);
        formGrid.add(addBtn, 1, 3);

        formBox.getChildren().addAll(formLabel, formGrid);
        return formBox;
    }

    private VBox createRoomTableSection() {
        VBox tableBox = new VBox(8);
        tableBox.setPadding(new Insets(15));

        HBox headerBox = new HBox(10);
        headerBox.setAlignment(Pos.CENTER_LEFT);

        Label tableLabel = new Label("All Rooms");
        tableLabel.setStyle("-fx-text-fill: #e8c4a0; -fx-font-weight: bold; -fx-font-size: 14;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button deleteRoomBtn = new Button("Delete Room");
        deleteRoomBtn.setStyle("-fx-padding: 8; -fx-font-size: 11; -fx-font-weight: bold;");
        deleteRoomBtn.setOnAction(e -> handleDeleteRoom());

        headerBox.getChildren().addAll(tableLabel, spacer, deleteRoomBtn);

        roomTableView = new TableView<>();
        roomTableView.setPrefHeight(350);
        roomTableView.setStyle("-fx-background-color: #2a2222;");

        TableColumn<Room, Integer> roomNoCol = new TableColumn<>("Room No");
        roomNoCol.setCellValueFactory(param -> new javafx.beans.property.SimpleObjectProperty<>(param.getValue().getRoomNo()));

        TableColumn<Room, String> typeCol = new TableColumn<>("Type");
        typeCol.setCellValueFactory(param -> new javafx.beans.property.SimpleObjectProperty<>(param.getValue().getType().toString()));

        TableColumn<Room, Double> priceCol = new TableColumn<>("Price (₹)");
        priceCol.setCellValueFactory(param -> new javafx.beans.property.SimpleObjectProperty<>(param.getValue().getPrice()));

        TableColumn<Room, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(param -> {
            String status = param.getValue().isAvailable() ? "Available" : "Occupied";
            return new javafx.beans.property.SimpleObjectProperty<>(status);
        });

        roomTableView.getColumns().addAll(roomNoCol, typeCol, priceCol, statusCol);
        refreshRoomTable();

        tableBox.getChildren().addAll(headerBox, roomTableView);
        return tableBox;
    }

    private void handleAddRoom() {
        try {
            int roomNo = Integer.parseInt(roomNoField.getText());
            RoomType type = roomTypeCombo.getValue();
            double price = Double.parseDouble(priceField.getText());

            // Validate room number
            if (roomNo < 101 || roomNo > 999) {
                showError("Room number must be between 101 and 999");
                return;
            }

            // Validate price
            if (price < 3000 || price > 10000) {
                showError("Price must be between ₹3000 and ₹10000");
                return;
            }

            if (dataStore.getRoomByNo(roomNo) != null) {
                showError("Room " + roomNo + " already exists");
                return;
            }

            if (type == null) {
                type = RoomType.SINGLE;
            }

            Room room = new Room(roomNo, type, price);
            dataStore.addRoom(room);

            roomNoField.clear();
            roomTypeCombo.setValue(null);
            priceField.clear();

            refreshRoomTable();
            updateAvailableRooms();
            refreshStatusBoard();
            showInfo("Room " + roomNo + " added successfully");
        } catch (NumberFormatException e) {
            showError("Please enter valid room number and price");
        }
    }

    private void handleDeleteRoom() {
        Room selectedRoom = roomTableView.getSelectionModel().getSelectedItem();
        if (selectedRoom == null) {
            showError("Please select a room to delete");
            return;
        }

        if (!selectedRoom.isAvailable()) {
            showError("Cannot delete an occupied room");
            return;
        }

        for (Booking booking : dataStore.getActiveBookings()) {
            if (booking.getRoomNo() == selectedRoom.getRoomNo()) {
                showError("Cannot delete room with active bookings");
                return;
            }
        }

        dataStore.removeRoom(selectedRoom);
        refreshRoomTable();
        updateAvailableRooms();
        refreshStatusBoard();
        showInfo("Room " + selectedRoom.getRoomNo() + " deleted successfully");
    }

    private void refreshRoomTable() {
        ArrayList<Room> rooms = dataStore.getAllRooms();
        ObservableList<Room> observableRooms = FXCollections.observableArrayList(rooms);
        roomTableView.setItems(observableRooms);
    }

    
    private VBox createBookingTab() {
        VBox mainBox = new VBox(12);
        mainBox.setPadding(new Insets(20));
        mainBox.setStyle("-fx-background-color: #36393a;");

        ScrollPane scrollPane = new ScrollPane();
        scrollPane.setFitToWidth(true);
        
        VBox contentBox = new VBox(12);

        
        Label titleLabel = new Label("Booking Management");
        titleLabel.setFont(new Font("Arial", 20));
        titleLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: #e8c4a0;");

        
        VBox formBox = createBookingFormSection();

        
        billingDisplayBox = createBillingDisplaySection();
        billingDisplayBox.setVisible(false);
        billingDisplayBox.setManaged(false);

        contentBox.getChildren().addAll(titleLabel, formBox, billingDisplayBox);
        scrollPane.setContent(contentBox);
        mainBox.getChildren().add(scrollPane);
        return mainBox;
    }

    private VBox createBillingDisplaySection() {
        VBox billingBox = new VBox(10);
        billingBox.setPadding(new Insets(15));
        billingBox.setStyle("-fx-border-color: #8b5a5a; -fx-border-width: 1; -fx-background-color: #4a3a3a;");

        Label billingLabel = new Label("Billing Summary & Payment");
        billingLabel.setStyle("-fx-text-fill: #e8c4a0; -fx-font-weight: bold; -fx-font-size: 14;");

        billingSummaryArea = new TextArea();
        billingSummaryArea.setWrapText(true);
        billingSummaryArea.setEditable(false);
        billingSummaryArea.setPrefRowCount(10);
        billingSummaryArea.setStyle("-fx-control-inner-background: #5a3f3f; -fx-text-fill: #ffffff; -fx-font-family: monospace; -fx-font-size: 11;");

        HBox paymentBox = new HBox(10);
        paymentBox.setAlignment(Pos.CENTER_LEFT);
        paymentBox.setPadding(new Insets(10));
        paymentBox.setStyle("-fx-border-color: #8b5a5a; -fx-border-width: 1;");

        Label paymentMethodLabel = new Label("Payment Method:");
        paymentMethodLabel.setStyle("-fx-text-fill: #f5e6d3;");

        paymentMethodCombo = new ComboBox<>();
        paymentMethodCombo.setItems(FXCollections.observableArrayList("💵 Cash", "💳 Credit Card", "🏧 Debit Card", "🧾 Cheque"));
        paymentMethodCombo.setValue("💵 Cash");
        paymentMethodCombo.setStyle("-fx-font-size: 11;");

        Region paymentSpacer = new Region();
        HBox.setHgrow(paymentSpacer, Priority.ALWAYS);

        Button receivePaymentBtn = new Button("Receive Payment");
        receivePaymentBtn.setStyle("-fx-padding: 10; -fx-font-size: 12; -fx-font-weight: bold;");
        receivePaymentBtn.setOnAction(e -> handleReceivePayment());

        Button cancelBtn = new Button("Cancel Billing");
        cancelBtn.setStyle("-fx-padding: 10; -fx-font-size: 12; -fx-font-weight: bold;");
        cancelBtn.setOnAction(e -> closeBillingDisplay());

        paymentBox.getChildren().addAll(paymentMethodLabel, paymentMethodCombo, paymentSpacer, receivePaymentBtn, cancelBtn);

        billingBox.getChildren().addAll(billingLabel, billingSummaryArea, paymentBox);
        return billingBox;
    }

    private VBox createBookingFormSection() {
        VBox formBox = new VBox(10);
        formBox.setPadding(new Insets(15));
        formBox.setStyle("-fx-border-color: #8b5a5a; -fx-border-width: 1; -fx-background-color: #4a3a3a;");

        Label formLabel = new Label("Create New Booking");
        formLabel.setStyle("-fx-text-fill: #e8c4a0; -fx-font-weight: bold; -fx-font-size: 14;");

        GridPane formGrid = new GridPane();
        formGrid.setHgap(16);
        formGrid.setVgap(10);

        Label guestLabel = new Label("Guest Name:");
        guestLabel.setStyle("-fx-text-fill: #f5e6d3;");
        guestNameField = new TextField();

        Label roomLabel = new Label("Select Room:");
        roomLabel.setStyle("-fx-text-fill: #f5e6d3;");
        roomComboBox = new ComboBox<>();
        roomComboBox.setCellFactory(param -> new ListCell<>() {
            @Override
            protected void updateItem(Room room, boolean empty) {
                super.updateItem(room, empty);
                setText(empty || room == null ? "" : formatRoomForDropdown(room));
            }
        });
        roomComboBox.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(Room room, boolean empty) {
                super.updateItem(room, empty);
                setText(empty || room == null ? "" : formatRoomForDropdown(room));
            }
        });
        updateAvailableRooms();

        VBox addOnsBox = new VBox(8);
        Label addOnsLabel = new Label("Select Add-ons");
        addOnsLabel.setStyle("-fx-text-fill: #e8c4a0; -fx-font-weight: bold;");

        breakfastCheckBox = new CheckBox("🍳 Breakfast (₹" + Billing.BREAKFAST_PRICE + "/night)");
        extraBedCheckBox = new CheckBox("🛏 Extra Bed (₹" + Billing.EXTRA_BED_PRICE + " per stay)");
        minibarCheckBox = new CheckBox("🥤 Minibar (₹" + Billing.MINIBAR_PRICE + " per stay)");

        breakfastCheckBox.setStyle("-fx-text-fill: #f5e6d3;");
        extraBedCheckBox.setStyle("-fx-text-fill: #f5e6d3;");
        minibarCheckBox.setStyle("-fx-text-fill: #f5e6d3;");

        addOnsBox.getChildren().addAll(addOnsLabel, breakfastCheckBox, extraBedCheckBox, minibarCheckBox);
        addOnsBox.setPadding(new Insets(10));
        addOnsBox.setStyle("-fx-background-color: #5a3f3f; -fx-border-color: #8b5a5a; -fx-border-width: 1;");

        Label checkInLabel = new Label("Check-In Date:");
        checkInLabel.setStyle("-fx-text-fill: #f5e6d3;");
        checkInPicker = new DatePicker();
        checkInPicker.setValue(LocalDate.now());

        Label checkOutLabel = new Label("Check-Out Date:");
        checkOutLabel.setStyle("-fx-text-fill: #f5e6d3;");
        checkOutPicker = new DatePicker();
        checkOutPicker.setValue(LocalDate.now().plusDays(1));

        Button bookBtn = new Button("Proceed to Billing");
        bookBtn.setStyle("-fx-padding: 10; -fx-font-size: 12; -fx-font-weight: bold;");
        bookBtn.setOnAction(e -> handleProceedToBilling());

        formGrid.add(guestLabel, 0, 0);
        formGrid.add(guestNameField, 1, 0);
        formGrid.add(roomLabel, 0, 1);
        formGrid.add(roomComboBox, 1, 1);
        formGrid.add(addOnsBox, 2, 1, 1, 3);
        formGrid.add(checkInLabel, 0, 2);
        formGrid.add(checkInPicker, 1, 2);
        formGrid.add(checkOutLabel, 0, 3);
        formGrid.add(checkOutPicker, 1, 3);
        formGrid.add(bookBtn, 1, 4);

        formBox.getChildren().addAll(formLabel, formGrid);
        return formBox;
    }

    private void updateAvailableRooms() {
        ArrayList<Room> allRooms = dataStore.getAllRooms();
        ArrayList<Room> availableRooms = new ArrayList<>();
        for (Room room : allRooms) {
            if (room.isAvailable()) {
                availableRooms.add(room);
            }
        }
        roomComboBox.setItems(FXCollections.observableArrayList(availableRooms));
    }

    private void handleProceedToBilling() {
        try {
            String guestName = guestNameField.getText().trim();
            Room selectedRoom = roomComboBox.getValue();
            LocalDate checkIn = checkInPicker.getValue();
            LocalDate checkOut = checkOutPicker.getValue();

            if (selectedRoom == null) {
                showError("Please select a room");
                return;
            }

            if (checkIn == null || checkOut == null || !checkOut.isAfter(checkIn)) {
                showError("Check-out date must be after check-in date.");
                return;
            }

            if (guestName.isEmpty()) {
                guestName = "Guest";
            }

            boolean includeBreakfast = breakfastCheckBox.isSelected();
            boolean includeExtraBed = extraBedCheckBox.isSelected();
            boolean includeMinibar = minibarCheckBox.isSelected();

            // Store billing details
            currentBillingRoom = selectedRoom;
            currentBillingGuestName = guestName;
            currentBillingCheckIn = checkIn;
            currentBillingCheckOut = checkOut;
            currentBillingBreakfast = includeBreakfast;
            currentBillingExtraBed = includeExtraBed;
            currentBillingMinibar = includeMinibar;

            // Create billing and display inline
            currentBilling = new Billing(selectedRoom, checkIn, checkOut);
            currentBilling.setIncludeBreakfast(includeBreakfast);
            currentBilling.setIncludeExtraBed(includeExtraBed);
            currentBilling.setIncludeMinibar(includeMinibar);

            billingSummaryArea.setText(currentBilling.getBillingSummary());
            paymentMethodCombo.setValue("💵 Cash");
            billingDisplayBox.setVisible(true);
            billingDisplayBox.setManaged(true);

        } catch (Exception e) {
            showError("Error: " + e.getMessage());
        }
    }

    private void handleReceivePayment() {
        if (currentBilling == null || currentBillingRoom == null) {
            showError("No billing information found");
            return;
        }

        String paymentMethod = paymentMethodCombo.getValue();
        if (paymentMethod == null || paymentMethod.isEmpty()) {
            showError("Please select a payment method");
            return;
        }

        // Complete the booking
        boolean success = bookingManager.bookRoom(
            currentBillingRoom.getRoomNo(),
            currentBillingGuestName,
            currentBillingCheckIn,
            currentBillingCheckOut
        );

        if (success) {
            showInfo("Payment received via " + paymentMethod + ". Booking confirmed!");
            
            // Clear form and close billing display
            guestNameField.clear();
            checkInPicker.setValue(LocalDate.now());
            checkOutPicker.setValue(LocalDate.now().plusDays(1));
            breakfastCheckBox.setSelected(false);
            extraBedCheckBox.setSelected(false);
            minibarCheckBox.setSelected(false);
            
            closeBillingDisplay();
            
            updateAvailableRooms();
            refreshGuestTable();
            refreshRoomTable();
            refreshStatusBoard();
        } else {
            showError("Booking failed. Room may not be available.");
        }
    }

    private void closeBillingDisplay() {
        billingDisplayBox.setVisible(false);
        billingDisplayBox.setManaged(false);
        currentBilling = null;
        currentBillingRoom = null;
    }

    private void refreshGuestTable() {
        if (guestTableView != null) {
            ArrayList<Booking> bookings = dataStore.getActiveBookings();
            guestTableView.setItems(FXCollections.observableArrayList(bookings));
        }
    }

    private VBox createGuestManagementTab() {
        VBox mainBox = new VBox(12);
        mainBox.setPadding(new Insets(20));
        mainBox.setStyle("-fx-background-color: #36393a;");

        Label titleLabel = new Label("Guest Management");
        titleLabel.setFont(new Font("Arial", 20));
        titleLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: #e8c4a0;");

        VBox tableBox = new VBox(8);
        tableBox.setPadding(new Insets(15));

        HBox headerBox = new HBox(10);
        headerBox.setAlignment(Pos.CENTER_LEFT);

        Label tableLabel = new Label("Current Guests");
        tableLabel.setStyle("-fx-text-fill: #e8c4a0; -fx-font-weight: bold; -fx-font-size: 14;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button requestServiceBtn = new Button("🧹 Request Housekeeping");
        requestServiceBtn.setStyle("-fx-padding: 8; -fx-font-size: 11; -fx-font-weight: bold;");
        requestServiceBtn.setOnAction(e -> handleRequestService());

        Button markCleanedBtn = new Button("✅ Mark Cleaned");
        markCleanedBtn.setStyle("-fx-padding: 8; -fx-font-size: 11; -fx-font-weight: bold;");
        markCleanedBtn.setOnAction(e -> handleMarkCleaned());

        Button checkoutBtn = new Button("Checkout");
        checkoutBtn.setStyle("-fx-padding: 8; -fx-font-size: 11; -fx-font-weight: bold;");
        checkoutBtn.setOnAction(e -> handleGuestCheckout());

        headerBox.getChildren().addAll(tableLabel, spacer, requestServiceBtn, markCleanedBtn, checkoutBtn);

        guestTableView = new TableView<>();
        guestTableView.setPrefHeight(400);
        guestTableView.setStyle("-fx-background-color: #2a2222;");

        TableColumn<Booking, Integer> bookingIdCol = new TableColumn<>("Booking ID");
        bookingIdCol.setCellValueFactory(param -> new javafx.beans.property.SimpleObjectProperty<>(param.getValue().getBookingId()));

        TableColumn<Booking, Integer> roomNoCol = new TableColumn<>("Room No");
        roomNoCol.setCellValueFactory(param -> new javafx.beans.property.SimpleObjectProperty<>(param.getValue().getRoomNo()));

        TableColumn<Booking, String> guestCol = new TableColumn<>("Guest Name");
        guestCol.setCellValueFactory(param -> new javafx.beans.property.SimpleObjectProperty<>(param.getValue().getGuestName()));

        TableColumn<Booking, LocalDate> checkInCol = new TableColumn<>("Check-In");
        checkInCol.setCellValueFactory(param -> new javafx.beans.property.SimpleObjectProperty<>(param.getValue().getCheckInDate()));

        TableColumn<Booking, LocalDate> checkOutCol = new TableColumn<>("Check-Out");
        checkOutCol.setCellValueFactory(param -> new javafx.beans.property.SimpleObjectProperty<>(param.getValue().getCheckOutDate()));

        TableColumn<Booking, Boolean> dndCol = new TableColumn<>("🚫 DND");
        dndCol.setCellFactory(param -> new TableCell<Booking, Boolean>() {
            @Override
            protected void updateItem(Boolean isDnd, boolean empty) {
                super.updateItem(isDnd, empty);
                if (empty) {
                    setGraphic(null);
                    return;
                }
                Booking booking = getTableView().getItems().get(getIndex());
                if (booking == null) {
                    setGraphic(null);
                    return;
                }
                Room room = dataStore.getRoomByNo(booking.getRoomNo());
                if (room == null) {
                    setGraphic(null);
                    return;
                }
                CheckBox dndCheckBox = new CheckBox();
                dndCheckBox.setSelected(room.isDoNotDisturb());
                dndCheckBox.setStyle("-fx-text-fill: #ffffff;");
                dndCheckBox.selectedProperty().addListener((obs, oldVal, newVal) -> {
                    room.setDoNotDisturb(newVal);
                    dataStore.updateRoom(room);
                    refreshStatusBoard();
                });
                setGraphic(dndCheckBox);
            }
        });
        dndCol.setPrefWidth(50);

        TableColumn<Booking, String> serviceCol = new TableColumn<>("🧹 Housekeeping Status");
        serviceCol.setCellValueFactory(param -> {
            Booking booking = param.getValue();
            Room room = dataStore.getRoomByNo(booking.getRoomNo());
            if (room != null) {
                return new javafx.beans.property.SimpleObjectProperty<>(getHousekeepingStatus(room));
            }
            return new javafx.beans.property.SimpleObjectProperty<>("None");
        });
        serviceCol.setPrefWidth(150);

        guestTableView.getColumns().addAll(bookingIdCol, roomNoCol, guestCol, checkInCol, checkOutCol, dndCol, serviceCol);
        refreshGuestTable();

        tableBox.getChildren().addAll(headerBox, guestTableView);
        mainBox.getChildren().addAll(titleLabel, tableBox);
        return mainBox;
    }

    private void handleRequestService() {
        Booking selected = guestTableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("Please select a guest to request service");
            return;
        }

        Room room = dataStore.getRoomByNo(selected.getRoomNo());
        if (room == null) {
            showError("Room not found");
            return;
        }

        room.setHousekeeping(true);
        room.setLastService("Requested");
        dataStore.updateRoom(room);
        refreshGuestTable();
        guestTableView.refresh();
        refreshStatusBoard();
        showInfo("Housekeeping requested for Room " + selected.getRoomNo());
    }

    private void handleMarkCleaned() {
        Booking selected = guestTableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("Please select a guest room to mark as cleaned");
            return;
        }

        Room room = dataStore.getRoomByNo(selected.getRoomNo());
        if (room == null) {
            showError("Room not found");
            return;
        }

        room.setHousekeeping(false);
        room.setLastService("Cleaned");
        dataStore.updateRoom(room);
        refreshGuestTable();
        guestTableView.refresh();
        refreshStatusBoard();
        showInfo("Room " + selected.getRoomNo() + " marked as cleaned");
    }

    private void handleGuestCheckout() {
        Booking selected = guestTableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("Please select a guest to checkout");
            return;
        }

        boolean success = bookingManager.checkout(selected.getBookingId());
        if (success) {
            updateAvailableRooms();
            refreshGuestTable();
            refreshRoomTable();
            refreshStatusBoard();
            showInfo("Checkout successful for " + selected.getGuestName());
        } else {
            showError("Checkout failed");
        }
    }

    
    private VBox createStatusBoardTab() {
        VBox mainBox = new VBox(12);
        mainBox.setPadding(new Insets(20));
        mainBox.setStyle("-fx-background-color: #36393a;");

        
        Label titleLabel = new Label("Real-Time Room Availability");
        titleLabel.setFont(new Font("Arial", 20));
        titleLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: #e8c4a0;");

        
        statusGrid = new GridPane();
        statusGrid.setHgap(15);
        statusGrid.setVgap(15);
        statusGrid.setPadding(new Insets(15));
        statusGrid.setStyle("-fx-background-color: #4a3a3a; -fx-border-color: #8b5a5a; -fx-padding: 15;");

        ScrollPane scrollPane = new ScrollPane(statusGrid);
        scrollPane.setFitToHeight(true);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefHeight(600);

        refreshStatusBoard();

        mainBox.getChildren().addAll(titleLabel, scrollPane);
        return mainBox;
    }

    private void refreshStatusBoard() {
        statusGrid.getChildren().clear();

        ArrayList<Room> rooms = dataStore.getAllRooms();
        int col = 0, row = 0;

        for (Room room : rooms) {
            if (col >= 5) {
                col = 0;
                row++;
            }

            VBox roomTile = createRoomStatusTile(room);
            statusGrid.add(roomTile, col, row);
            col++;
        }
    }

    private VBox createRoomStatusTile(Room room) {
        VBox tile = new VBox(6);
        tile.setPrefSize(140, 140);
        tile.setAlignment(Pos.CENTER);
        tile.setPadding(new Insets(12));

        String bgColor, textStyle;

        if (room.isHousekeeping()) {
            bgColor = "-fx-background-color: #d4c5a9;";
            textStyle = "-fx-text-fill: #36393a;";
        } else if (room.isAvailable()) {
            bgColor = "-fx-background-color: #8b5a5a;";
            textStyle = "-fx-text-fill: #ffffff;";
        } else {
            bgColor = "-fx-background-color: #36393a;";
            textStyle = "-fx-text-fill: #ffffff;";
        }

        tile.setStyle(bgColor + "-fx-border-width: 2; -fx-border-color: #36393a; -fx-border-radius: 6; -fx-background-radius: 6;");

        Label roomNoLabel = new Label("Room " + room.getRoomNo());
        roomNoLabel.setStyle(textStyle + "-fx-font-size: 14; -fx-font-weight: bold;");

        Label typeLabel = new Label(room.getType().getDescription());
        typeLabel.setStyle(textStyle + "-fx-font-size: 12;");

        String status = room.isAvailable() ? "AVAILABLE" : "OCCUPIED";
        Label statusLabel = new Label(status);
        statusLabel.setStyle(textStyle + "-fx-font-size: 11; -fx-font-weight: bold;");

        Label priceLabel = new Label("₹" + (int) room.getPrice());
        priceLabel.setStyle(textStyle + "-fx-font-size: 11;");

        tile.getChildren().addAll(roomNoLabel, typeLabel, statusLabel, priceLabel);

        if (room.isDoNotDisturb()) {
            Label dndLabel = new Label("🚫 DND");
            dndLabel.setStyle(textStyle + "-fx-font-size: 10; -fx-font-style: italic;");
            tile.getChildren().add(dndLabel);
        }

        String housekeepingStatus = getHousekeepingStatus(room);
        if (!"None".equalsIgnoreCase(housekeepingStatus)) {
            Label hkLabel = new Label("🧹 HK: " + housekeepingStatus);
            hkLabel.setStyle(textStyle + "-fx-font-size: 10; -fx-font-style: italic;");
            tile.getChildren().add(hkLabel);
        }

        if (room.getOccupiedBy() != null) {
            Label guestLabel = new Label("By: " + room.getOccupiedBy());
            guestLabel.setStyle(textStyle + "-fx-font-size: 9; -fx-font-style: italic;");
            tile.getChildren().add(guestLabel);
        }

        return tile;
    }

    
    public void startAvailabilityUpdater() {
        availabilityUpdater = new AvailabilityUpdater(v -> {
            Platform.runLater(this::refreshStatusBoard);
        });

        updaterThread = new Thread(availabilityUpdater);
        updaterThread.setDaemon(true);
        updaterThread.start();
    }

    public void stopAvailabilityUpdater() {
        if (availabilityUpdater != null) {
            availabilityUpdater.stop();
        }
    }

    private String formatRoomForDropdown(Room room) {
        return "Rm " + room.getRoomNo() + " | " + room.getType() + " | ₹" + (int) room.getPrice();
    }

    private String getHousekeepingStatus(Room room) {
        if (room == null) {
            return "None";
        }
        if (room.isHousekeeping()) {
            return "Requested";
        }
        String lastService = room.getLastService();
        if ("Cleaned".equalsIgnoreCase(lastService)) {
            return "Cleaned";
        }
        return "None";
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showInfo(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Information");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
