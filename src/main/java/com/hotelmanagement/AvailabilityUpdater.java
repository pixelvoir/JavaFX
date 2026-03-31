package com.hotelmanagement;

import java.util.function.Consumer;

public class AvailabilityUpdater implements Runnable {
    private Consumer<Void> callback;
    private volatile boolean running = true;

    public AvailabilityUpdater(Consumer<Void> callback) {
        this.callback = callback;
    }

    @Override
    public void run() {
        while (running) {
            try {
                Thread.sleep(5000);
                if (callback != null) {
                    callback.accept(null);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    public void stop() {
        running = false;
    }
}
