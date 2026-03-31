package com.hotelmanagement;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.TabPane;
import javafx.stage.Stage;
import javafx.stage.Screen;
import javafx.geometry.Rectangle2D;

public class HotelManagementApp extends Application {
    private DataStore dataStore;
    private UIController uiController;

    @Override
    public void start(Stage primaryStage) {
        try {
            dataStore = DataStore.getInstance();

            FileHandling.loadRooms(dataStore);
            FileHandling.loadBookings(dataStore);

            if (dataStore.getAllRooms().isEmpty()) {
                addSampleData();
            }

            uiController = new UIController(dataStore);
            TabPane tabPane = uiController.createTabPane();
            Scene scene = new Scene(tabPane, 1200, 800);

            
            String cssResource = getClass().getResource("/styles/theme.css").toExternalForm();
            scene.getStylesheets().add(cssResource);

            primaryStage.setTitle("Hotel Management System");
            primaryStage.setScene(scene);

            Rectangle2D primScreenBounds = Screen.getPrimary().getVisualBounds();
            primaryStage.setX((primScreenBounds.getWidth() - 1200) / 2);
            primaryStage.setY((primScreenBounds.getHeight() - 800) / 2);

            uiController.startAvailabilityUpdater();

            primaryStage.setOnCloseRequest(e -> {
                uiController.stopAvailabilityUpdater();
                FileHandling.saveRooms(dataStore);
                FileHandling.saveBookings(dataStore);
            });

            primaryStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void addSampleData() {
        RoomType[] types = {RoomType.SINGLE, RoomType.DOUBLE, RoomType.DELUXE, RoomType.SUITE};
        double[] prices = {3000, 5000, 7500, 10000};
        
        for (int i = 0; i < 10; i++) {
            int roomNo = 101 + i;
            RoomType type = types[i % types.length];
            double price = prices[i % prices.length];
            dataStore.addRoom(new Room(roomNo, type, price));
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
