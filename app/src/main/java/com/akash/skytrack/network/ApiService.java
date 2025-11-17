package com.akash.skytrack.network;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;
import com.akash.skytrack.model.ApiResponse;

/**
 * Retrofit API Service interface
 * Defines all API endpoints for AviationStack
 */
public interface ApiService {
    
    /**
     * Get flight status by flight IATA code
     * 
     * @param accessKey AviationStack API key
     * @param flightIata Flight IATA code (e.g., "UA123")
     * @return API response with flight data
     */
    @GET("flights")
    Call<ApiResponse> getFlightStatus(
        @Query("access_key") String accessKey,
        @Query("flight_iata") String flightIata
    );
    
    /**
     * Get flight status with additional parameters
     * 
     * @param accessKey AviationStack API key
     * @param flightIata Flight IATA code
     * @param limit Number of results to return
     * @return API response with flight data
     */
    @GET("flights")
    Call<ApiResponse> getFlightStatusWithLimit(
        @Query("access_key") String accessKey,
        @Query("flight_iata") String flightIata,
        @Query("limit") int limit
    );
}
