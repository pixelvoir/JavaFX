package com.hotelmanagement;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.Map;


public class Billing {
    
    // Room type tax rates (%)
    private static final Map<RoomType, Double> ROOM_TYPE_TAX_RATES = new HashMap<>();
    static {
        ROOM_TYPE_TAX_RATES.put(RoomType.SINGLE, 5.0);      // 5% tax
        ROOM_TYPE_TAX_RATES.put(RoomType.DOUBLE, 8.0);      // 8% tax
        ROOM_TYPE_TAX_RATES.put(RoomType.DELUXE, 12.0);     // 12% Deluxe Room Tax
        ROOM_TYPE_TAX_RATES.put(RoomType.SUITE, 15.0);      // 15% Suite Luxury Tax
    }

    // Add-ons and their prices
    public static final double BREAKFAST_PRICE = 500.0;     
    public static final double EXTRA_BED_PRICE = 1500.0;   
    public static final double MINIBAR_PRICE = 2000.0;      

    private Room room;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private boolean includeBreakfast;
    private boolean includeExtraBed;
    private boolean includeMinibar;

    public Billing(Room room, LocalDate checkInDate, LocalDate checkOutDate) {
        this.room = room;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.includeBreakfast = false;
        this.includeExtraBed = false;
        this.includeMinibar = false;
    }

    public void setIncludeBreakfast(boolean include) {
        this.includeBreakfast = include;
    }

    public void setIncludeExtraBed(boolean include) {
        this.includeExtraBed = include;
    }

    public void setIncludeMinibar(boolean include) {
        this.includeMinibar = include;
    }

    /**
     * Calculate number of nights between check-in and check-out
     */
    public long getNumberOfNights() {
        return ChronoUnit.DAYS.between(checkInDate, checkOutDate);
    }

    /**
     * Calculate base room rent (price * nights)
     */
    public double getBaseRent() {
        long nights = getNumberOfNights();
        return room.getPrice() * nights;
    }

    /**
     * Get room-type specific tax name and amount
     */
    public String getTaxName() {
        switch (room.getType()) {
            case DELUXE:
                return "Deluxe Room Tax";
            case SUITE:
                return "Suite Luxury Tax";
            default:
                return "GST/Tax";
        }
    }

    /**
     * Calculate room-type tax
     */
    public double getRoomTypeTax() {
        double baseRent = getBaseRent();
        double taxRate = ROOM_TYPE_TAX_RATES.getOrDefault(room.getType(), 5.0);
        return (baseRent * taxRate) / 100.0;
    }

    /**
     * Calculate breakfast charges (if selected)
     */
    public double getBreakfastCharges() {
        if (!includeBreakfast) return 0.0;
        long nights = getNumberOfNights();
        return BREAKFAST_PRICE * nights;
    }

    /**
     * Calculate extra bed charges (if selected)
     */
    public double getExtraBedCharges() {
        return includeExtraBed ? EXTRA_BED_PRICE : 0.0;
    }

    /**
     * Calculate minibar charges (if selected)
     */
    public double getMinibarCharges() {
        return includeMinibar ? MINIBAR_PRICE : 0.0;
    }

    /**
     * Calculate total service charge (5% of subtotal)
     */
    public double getServiceCharge() {
        double subtotal = getBaseRent() + getRoomTypeTax() + 
                         getBreakfastCharges() + getExtraBedCharges() + getMinibarCharges();
        return (subtotal * 5.0) / 100.0;
    }

    /**
     * Calculate grand total
     */
    public double getGrandTotal() {
        return getBaseRent() + getRoomTypeTax() + getBreakfastCharges() + 
               getExtraBedCharges() + getMinibarCharges() + getServiceCharge();
    }

    /**
     * Get formatted billing summary
     */
    public String getBillingSummary() {
        StringBuilder sb = new StringBuilder();
        sb.append("BILLING SUMMARY:\n\n");
        sb.append("Room: ").append(room.getRoomNo()).append(" | ").append(room.getType()).append("\n");
        sb.append("Check-in: ").append(checkInDate).append("\n");
        sb.append("Check-out: ").append(checkOutDate).append("\n");
        sb.append("Nights: ").append(getNumberOfNights()).append("\n\n");

        sb.append("CHARGES:\n");
        sb.append(String.format("Room Rent (₹%.0f/night): ₹%.2f\n", room.getPrice(), getBaseRent()));
        sb.append(String.format("%s (%.0f%%): ₹%.2f\n", getTaxName(), 
                               ROOM_TYPE_TAX_RATES.get(room.getType()), getRoomTypeTax()));

        if (includeBreakfast || includeExtraBed || includeMinibar) {
            sb.append("\nAdd On Charges:\n");
            if (includeBreakfast) {
                sb.append(String.format("Breakfast (₹%.0f/night): ₹%.2f\n", BREAKFAST_PRICE, getBreakfastCharges()));
            }
            if (includeExtraBed) {
                sb.append(String.format("Extra Bed: ₹%.2f\n", getExtraBedCharges()));
            }
            if (includeMinibar) {
                sb.append(String.format("Minibar: ₹%.2f\n", getMinibarCharges()));
            }
        }

        sb.append(String.format("Service Charge (5%%): ₹%.2f\n\n", getServiceCharge()));
        sb.append(String.format("GRAND TOTAL: ₹%.2f\n", getGrandTotal()));
        
        return sb.toString();
    }
}
