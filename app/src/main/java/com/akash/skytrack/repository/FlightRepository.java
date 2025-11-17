package com.akash.skytrack.repository;

import android.util.Log;
import com.akash.skytrack.model.ApiResponse;
import com.akash.skytrack.model.Flight;
import com.akash.skytrack.network.ApiClient;
import com.akash.skytrack.network.ApiService;
import com.akash.skytrack.utils.Constants;
import com.akash.skytrack.utils.InputValidator;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * Flight Repository - Handles data operations and business logic
 * Single source of truth for flight data
 */
public class FlightRepository {
    
    private static final String TAG = "FlightRepository";
    private final ApiService apiService;
    
    public FlightRepository() {
        this.apiService = ApiClient.getApiService();
    }
    
    /**
     * Callback interface for repository operations
     */
    public interface FlightCallback {
        void onSuccess(Flight flight);
        void onError(String errorMessage);
    }
    
    /**
     * Get flight status from API
     * 
     * @param flightNumber Flight IATA code
     * @param callback Callback for success/error
     */
    public void getFlightStatus(String flightNumber, FlightCallback callback) {
        // Validate input
        if (!InputValidator.isValidFlightNumber(flightNumber)) {
            callback.onError(Constants.ERROR_INVALID_INPUT);
            return;
        }
        
        // Clean the flight number
        String cleanedFlightNumber = InputValidator.cleanFlightNumber(flightNumber);
        
        Log.d(TAG, "Fetching flight status for: " + cleanedFlightNumber);
        
        // Make API call
        Call<ApiResponse> call = apiService.getFlightStatus(
            Constants.API_KEY,
            cleanedFlightNumber
        );
        
        call.enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    handleApiResponse(response.body(), callback);
                } else {
                    // Handle HTTP errors
                    handleHttpError(response.code(), callback);
                }
            }
            
            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                Log.e(TAG, "API call failed", t);
                handleNetworkError(t, callback);
            }
        });
    }
    
    /**
     * Handle successful API response
     */
    private void handleApiResponse(ApiResponse apiResponse, FlightCallback callback) {
        try {
            List<ApiResponse.FlightData> flightDataList = apiResponse.getData();
            
            if (flightDataList == null || flightDataList.isEmpty()) {
                callback.onError(Constants.ERROR_NOT_FOUND);
                return;
            }
            
            // Get the first flight from the list
            ApiResponse.FlightData flightData = flightDataList.get(0);
            
            // Transform API response to Flight model
            Flight flight = transformToFlight(flightData);
            
            callback.onSuccess(flight);
            
        } catch (Exception e) {
            Log.e(TAG, "Error processing API response", e);
            callback.onError(Constants.ERROR_GENERIC);
        }
    }
    
    /**
     * Transform ApiResponse.FlightData to Flight model
     */
    private Flight transformToFlight(ApiResponse.FlightData flightData) {
        Flight flight = new Flight();
        
        // Flight information
        if (flightData.getFlight() != null) {
            flight.setFlightNumber(flightData.getFlight().getIata());
        }
        
        // Airline information
        if (flightData.getAirline() != null) {
            flight.setAirline(flightData.getAirline().getName());
        }
        
        // Departure information
        if (flightData.getDeparture() != null) {
            ApiResponse.DepartureInfo departure = flightData.getDeparture();
            flight.setDepartureAirport(departure.getAirport());
            flight.setDepartureAirportCode(departure.getIata());
            flight.setDepartureGate(departure.getGate() != null ? departure.getGate() : "N/A");
            
            // Use actual time if available, otherwise estimated, otherwise scheduled
            String departureTime = departure.getActual() != null ? departure.getActual() :
                                  departure.getEstimated() != null ? departure.getEstimated() :
                                  departure.getScheduled();
            flight.setDepartureTime(formatDateTime(departureTime));
        }
        
        // Arrival information
        if (flightData.getArrival() != null) {
            ApiResponse.ArrivalInfo arrival = flightData.getArrival();
            flight.setArrivalAirport(arrival.getAirport());
            flight.setArrivalAirportCode(arrival.getIata());
            flight.setArrivalGate(arrival.getGate() != null ? arrival.getGate() : "N/A");
            
            // Use actual time if available, otherwise estimated, otherwise scheduled
            String arrivalTime = arrival.getActual() != null ? arrival.getActual() :
                                arrival.getEstimated() != null ? arrival.getEstimated() :
                                arrival.getScheduled();
            flight.setArrivalTime(formatDateTime(arrivalTime));
        }
        
        // Flight status and date
        flight.setStatus(flightData.getFlightStatus());
        flight.setFlightDate(flightData.getFlightDate());
        
        return flight;
    }
    
    /**
     * Format ISO 8601 datetime string to readable format
     * Input: "2025-11-17T10:00:00+00:00"
     * Output: "10:00 AM"
     */
    private String formatDateTime(String isoDateTime) {
        if (isoDateTime == null || isoDateTime.isEmpty()) {
            return "N/A";
        }
        
        try {
            // Parse ISO 8601 format
            SimpleDateFormat inputFormat = new SimpleDateFormat(
                "yyyy-MM-dd'T'HH:mm:ssXXX", 
                Locale.getDefault()
            );
            Date date = inputFormat.parse(isoDateTime);
            
            if (date != null) {
                // Format to readable time
                SimpleDateFormat outputFormat = new SimpleDateFormat(
                    "hh:mm a", 
                    Locale.getDefault()
                );
                return outputFormat.format(date);
            }
        } catch (Exception e) {
            Log.e(TAG, "Error parsing datetime: " + isoDateTime, e);
        }
        
        return isoDateTime; // Return original if parsing fails
    }
    
    /**
     * Handle HTTP error responses
     */
    private void handleHttpError(int httpCode, FlightCallback callback) {
        Log.e(TAG, "HTTP error: " + httpCode);
        
        switch (httpCode) {
            case 404:
                callback.onError(Constants.ERROR_NOT_FOUND);
                break;
            case 429:
                callback.onError(Constants.ERROR_API_LIMIT);
                break;
            case 401:
            case 403:
                callback.onError("Invalid API key");
                break;
            case 500:
            case 502:
            case 503:
                callback.onError("Server error. Please try again later.");
                break;
            default:
                callback.onError(Constants.ERROR_GENERIC);
        }
    }
    
    /**
     * Handle network/connectivity errors
     */
    private void handleNetworkError(Throwable error, FlightCallback callback) {
        String errorMessage = error.getMessage();
        
        if (errorMessage != null && 
            (errorMessage.contains("Unable to resolve host") || 
             errorMessage.contains("timeout") ||
             errorMessage.contains("failed to connect"))) {
            callback.onError(Constants.ERROR_NETWORK);
        } else {
            callback.onError(Constants.ERROR_GENERIC);
        }
    }
}
