package com.akash.skytrack.ui;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.akash.skytrack.R;
import com.akash.skytrack.model.Flight;
import com.akash.skytrack.utils.Constants;
import com.akash.skytrack.utils.InputValidator;

/**
 * ResultActivity - Display flight details
 */
public class ResultActivity extends AppCompatActivity {
    
    private TextView tvFlightNumber;
    private TextView tvAirline;
    private TextView tvStatus;
    private TextView tvDepartureAirport;
    private TextView tvDepartureGate;
    private TextView tvDepartureTime;
    private TextView tvArrivalAirport;
    private TextView tvArrivalGate;
    private TextView tvArrivalTime;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);
        
        // Enable back button
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        
        // Initialize views
        initViews();
        
        // Get flight data from intent
        Flight flight = (Flight) getIntent().getSerializableExtra(Constants.INTENT_FLIGHT_DATA);
        
        if (flight != null) {
            displayFlightInfo(flight);
        } else {
            finish(); // Close activity if no data
        }
    }
    
    private void initViews() {
        tvFlightNumber = findViewById(R.id.tvFlightNumber);
        tvAirline = findViewById(R.id.tvAirline);
        tvStatus = findViewById(R.id.tvStatus);
        tvDepartureAirport = findViewById(R.id.tvDepartureAirport);
        tvDepartureGate = findViewById(R.id.tvDepartureGate);
        tvDepartureTime = findViewById(R.id.tvDepartureTime);
        tvArrivalAirport = findViewById(R.id.tvArrivalAirport);
        tvArrivalGate = findViewById(R.id.tvArrivalGate);
        tvArrivalTime = findViewById(R.id.tvArrivalTime);
    }
    
    private void displayFlightInfo(Flight flight) {
        // Flight number with formatting
        String formattedFlightNumber = InputValidator.formatFlightNumber(
            flight.getFlightNumber() != null ? flight.getFlightNumber() : "N/A"
        );
        tvFlightNumber.setText(formattedFlightNumber);
        
        // Airline
        tvAirline.setText(flight.getAirline() != null ? flight.getAirline() : "Unknown Airline");
        
        // Status with color and emoji
        tvStatus.setText(flight.getFormattedStatus());
        tvStatus.setTextColor(flight.getStatusColor());
        
        // Departure info
        String depAirport = (flight.getDepartureAirportCode() != null ? 
            flight.getDepartureAirportCode() + " - " : "") +
            (flight.getDepartureAirport() != null ? flight.getDepartureAirport() : "Unknown");
        tvDepartureAirport.setText(depAirport);
        tvDepartureGate.setText(flight.getDepartureGate() != null ? flight.getDepartureGate() : "N/A");
        tvDepartureTime.setText(flight.getDepartureTime() != null ? flight.getDepartureTime() : "N/A");
        
        // Arrival info
        String arrAirport = (flight.getArrivalAirportCode() != null ? 
            flight.getArrivalAirportCode() + " - " : "") +
            (flight.getArrivalAirport() != null ? flight.getArrivalAirport() : "Unknown");
        tvArrivalAirport.setText(arrAirport);
        tvArrivalGate.setText(flight.getArrivalGate() != null ? flight.getArrivalGate() : "N/A");
        tvArrivalTime.setText(flight.getArrivalTime() != null ? flight.getArrivalTime() : "N/A");
    }
    
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
