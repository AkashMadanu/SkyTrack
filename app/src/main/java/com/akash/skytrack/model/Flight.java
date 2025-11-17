package com.akash.skytrack.model;

import android.graphics.Color;
import java.io.Serializable;

/**
 * Flight data model - Clean, UI-friendly representation
 * This class is used to display flight information in the UI
 */
public class Flight implements Serializable {
    
    private String flightNumber;
    private String airline;
    private String departureAirport;
    private String departureAirportCode;
    private String arrivalAirport;
    private String arrivalAirportCode;
    private String departureTime;
    private String arrivalTime;
    private String departureGate;
    private String arrivalGate;
    private String status;
    private String flightDate;
    
    // Constructor
    public Flight() {
    }
    
    // Getters and Setters
    public String getFlightNumber() {
        return flightNumber;
    }
    
    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }
    
    public String getAirline() {
        return airline;
    }
    
    public void setAirline(String airline) {
        this.airline = airline;
    }
    
    public String getDepartureAirport() {
        return departureAirport;
    }
    
    public void setDepartureAirport(String departureAirport) {
        this.departureAirport = departureAirport;
    }
    
    public String getDepartureAirportCode() {
        return departureAirportCode;
    }
    
    public void setDepartureAirportCode(String departureAirportCode) {
        this.departureAirportCode = departureAirportCode;
    }
    
    public String getArrivalAirport() {
        return arrivalAirport;
    }
    
    public void setArrivalAirport(String arrivalAirport) {
        this.arrivalAirport = arrivalAirport;
    }
    
    public String getArrivalAirportCode() {
        return arrivalAirportCode;
    }
    
    public void setArrivalAirportCode(String arrivalAirportCode) {
        this.arrivalAirportCode = arrivalAirportCode;
    }
    
    public String getDepartureTime() {
        return departureTime;
    }
    
    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }
    
    public String getArrivalTime() {
        return arrivalTime;
    }
    
    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }
    
    public String getDepartureGate() {
        return departureGate;
    }
    
    public void setDepartureGate(String departureGate) {
        this.departureGate = departureGate;
    }
    
    public String getArrivalGate() {
        return arrivalGate;
    }
    
    public void setArrivalGate(String arrivalGate) {
        this.arrivalGate = arrivalGate;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public String getFlightDate() {
        return flightDate;
    }
    
    public void setFlightDate(String flightDate) {
        this.flightDate = flightDate;
    }
    
    /**
     * Get user-friendly status text
     */
    public String getFormattedStatus() {
        if (status == null) return "Unknown";
        
        switch (status.toLowerCase()) {
            case "active":
            case "en-route":
                return "✈️ In Flight";
            case "scheduled":
                return "🕒 Scheduled";
            case "landed":
                return "✅ Landed";
            case "cancelled":
                return "❌ Cancelled";
            case "delayed":
                return "⚠️ Delayed";
            default:
                return status;
        }
    }
    
    /**
     * Get status color for UI
     */
    public int getStatusColor() {
        if (status == null) return Color.GRAY;
        
        switch (status.toLowerCase()) {
            case "active":
            case "en-route":
            case "scheduled":
                return Color.parseColor("#4CAF50"); // Green
            case "landed":
                return Color.parseColor("#2196F3"); // Blue
            case "delayed":
                return Color.parseColor("#FF9800"); // Orange
            case "cancelled":
                return Color.parseColor("#F44336"); // Red
            default:
                return Color.GRAY;
        }
    }
}
