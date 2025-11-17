package com.akash.skytrack.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * API Response models - Maps directly to AviationStack JSON structure
 * These classes use Gson annotations to parse the JSON response
 */
public class ApiResponse {
    
    @SerializedName("pagination")
    private Pagination pagination;
    
    @SerializedName("data")
    private List<FlightData> data;
    
    public Pagination getPagination() {
        return pagination;
    }
    
    public List<FlightData> getData() {
        return data;
    }
    
    // Inner class for pagination info
    public static class Pagination {
        @SerializedName("limit")
        private int limit;
        
        @SerializedName("offset")
        private int offset;
        
        @SerializedName("count")
        private int count;
        
        @SerializedName("total")
        private int total;
        
        public int getCount() {
            return count;
        }
    }
    
    // Inner class for flight data
    public static class FlightData {
        @SerializedName("flight_date")
        private String flightDate;
        
        @SerializedName("flight_status")
        private String flightStatus;
        
        @SerializedName("flight")
        private FlightInfo flight;
        
        @SerializedName("airline")
        private AirlineInfo airline;
        
        @SerializedName("departure")
        private DepartureInfo departure;
        
        @SerializedName("arrival")
        private ArrivalInfo arrival;
        
        public String getFlightDate() {
            return flightDate;
        }
        
        public String getFlightStatus() {
            return flightStatus;
        }
        
        public FlightInfo getFlight() {
            return flight;
        }
        
        public AirlineInfo getAirline() {
            return airline;
        }
        
        public DepartureInfo getDeparture() {
            return departure;
        }
        
        public ArrivalInfo getArrival() {
            return arrival;
        }
    }
    
    // Flight information
    public static class FlightInfo {
        @SerializedName("number")
        private String number;
        
        @SerializedName("iata")
        private String iata;
        
        @SerializedName("icao")
        private String icao;
        
        public String getNumber() {
            return number;
        }
        
        public String getIata() {
            return iata;
        }
    }
    
    // Airline information
    public static class AirlineInfo {
        @SerializedName("name")
        private String name;
        
        @SerializedName("iata")
        private String iata;
        
        @SerializedName("icao")
        private String icao;
        
        public String getName() {
            return name;
        }
        
        public String getIata() {
            return iata;
        }
    }
    
    // Departure information
    public static class DepartureInfo {
        @SerializedName("airport")
        private String airport;
        
        @SerializedName("iata")
        private String iata;
        
        @SerializedName("icao")
        private String icao;
        
        @SerializedName("gate")
        private String gate;
        
        @SerializedName("scheduled")
        private String scheduled;
        
        @SerializedName("estimated")
        private String estimated;
        
        @SerializedName("actual")
        private String actual;
        
        public String getAirport() {
            return airport;
        }
        
        public String getIata() {
            return iata;
        }
        
        public String getGate() {
            return gate;
        }
        
        public String getScheduled() {
            return scheduled;
        }
        
        public String getEstimated() {
            return estimated;
        }
        
        public String getActual() {
            return actual;
        }
    }
    
    // Arrival information
    public static class ArrivalInfo {
        @SerializedName("airport")
        private String airport;
        
        @SerializedName("iata")
        private String iata;
        
        @SerializedName("icao")
        private String icao;
        
        @SerializedName("gate")
        private String gate;
        
        @SerializedName("scheduled")
        private String scheduled;
        
        @SerializedName("estimated")
        private String estimated;
        
        @SerializedName("actual")
        private String actual;
        
        public String getAirport() {
            return airport;
        }
        
        public String getIata() {
            return iata;
        }
        
        public String getGate() {
            return gate;
        }
        
        public String getScheduled() {
            return scheduled;
        }
        
        public String getEstimated() {
            return estimated;
        }
        
        public String getActual() {
            return actual;
        }
    }
}
