package com.akash.skytrack.utils;

import java.util.regex.Pattern;

/**
 * Input validation utilities
 */
public class InputValidator {
    
    // Pattern for flight number: 2-3 letters followed by numbers
    // Examples: UA123, AA1234, DL456
    private static final Pattern FLIGHT_NUMBER_PATTERN = 
        Pattern.compile("^[A-Z]{2,3}\\d{1,4}$", Pattern.CASE_INSENSITIVE);
    
    /**
     * Validate flight number format
     * 
     * @param flightNumber Input flight number
     * @return true if valid, false otherwise
     */
    public static boolean isValidFlightNumber(String flightNumber) {
        if (flightNumber == null || flightNumber.trim().isEmpty()) {
            return false;
        }
        
        String cleaned = cleanFlightNumber(flightNumber);
        
        // Check length
        if (cleaned.length() < Constants.MIN_FLIGHT_NUMBER_LENGTH || 
            cleaned.length() > Constants.MAX_FLIGHT_NUMBER_LENGTH) {
            return false;
        }
        
        // Check pattern
        return FLIGHT_NUMBER_PATTERN.matcher(cleaned).matches();
    }
    
    /**
     * Clean flight number by removing spaces and converting to uppercase
     * 
     * @param flightNumber Raw input
     * @return Cleaned flight number
     */
    public static String cleanFlightNumber(String flightNumber) {
        if (flightNumber == null) {
            return "";
        }
        return flightNumber.trim().replaceAll("\\s+", "").toUpperCase();
    }
    
    /**
     * Format flight number for display
     * Adds space between airline code and number
     * Example: UA123 -> UA 123
     * 
     * @param flightNumber Flight number
     * @return Formatted flight number
     */
    public static String formatFlightNumber(String flightNumber) {
        if (flightNumber == null || flightNumber.isEmpty()) {
            return flightNumber;
        }
        
        // Find where digits start
        int digitIndex = -1;
        for (int i = 0; i < flightNumber.length(); i++) {
            if (Character.isDigit(flightNumber.charAt(i))) {
                digitIndex = i;
                break;
            }
        }
        
        if (digitIndex > 0) {
            String airlineCode = flightNumber.substring(0, digitIndex);
            String number = flightNumber.substring(digitIndex);
            return airlineCode + " " + number;
        }
        
        return flightNumber;
    }
}
