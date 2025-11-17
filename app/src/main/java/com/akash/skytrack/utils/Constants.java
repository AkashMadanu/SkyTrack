package com.akash.skytrack.utils;

import com.akash.skytrack.BuildConfig;

/**
 * Constants used throughout the application
 */
public class Constants {
    
    // API Configuration
    public static final String API_KEY = BuildConfig.AVIATIONSTACK_API_KEY;
    public static final String BASE_URL = "https://api.aviationstack.com/v1/";
    
    // Intent Keys
    public static final String INTENT_FLIGHT_DATA = "flight_data";
    
    // Error Messages
    public static final String ERROR_NETWORK = "Please check your internet connection";
    public static final String ERROR_NOT_FOUND = "Flight not found";
    public static final String ERROR_INVALID_INPUT = "Please enter a valid flight number";
    public static final String ERROR_API_LIMIT = "Service temporarily unavailable. Please try again later.";
    public static final String ERROR_GENERIC = "Unable to fetch flight status. Please try again.";
    
    // Validation
    public static final int MIN_FLIGHT_NUMBER_LENGTH = 4;
    public static final int MAX_FLIGHT_NUMBER_LENGTH = 8;
    
    // Request timeouts (seconds)
    public static final int TIMEOUT_SECONDS = 30;
}
