package com.akash.skytrack.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.akash.skytrack.R;
import com.akash.skytrack.model.Flight;
import com.akash.skytrack.utils.Constants;
import com.akash.skytrack.viewmodel.FlightViewModel;

/**
 * MainActivity - Search screen for entering flight number
 */
public class MainActivity extends AppCompatActivity {
    
    private EditText etFlightNumber;
    private Button btnSearch;
    private ProgressBar progressBar;
    private TextView tvError;
    private FlightViewModel viewModel;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        // Initialize views
        initViews();
        
        // Initialize ViewModel
        viewModel = new ViewModelProvider(this).get(FlightViewModel.class);
        
        // Set up observers
        setupObservers();
        
        // Set up click listeners
        setupClickListeners();
    }
    
    private void initViews() {
        etFlightNumber = findViewById(R.id.etFlightNumber);
        btnSearch = findViewById(R.id.btnSearch);
        progressBar = findViewById(R.id.progressBar);
        tvError = findViewById(R.id.tvError);
    }
    
    private void setupObservers() {
        // Observe flight data
        viewModel.getFlightLiveData().observe(this, flight -> {
            if (flight != null) {
                navigateToResultActivity(flight);
            }
        });
        
        // Observe loading state
        viewModel.getLoadingLiveData().observe(this, isLoading -> {
            if (isLoading != null) {
                progressBar.setVisibility(isLoading ? View.VISIBLE : View.GONE);
                btnSearch.setEnabled(!isLoading);
                tvError.setVisibility(View.GONE);
            }
        });
        
        // Observe errors
        viewModel.getErrorLiveData().observe(this, errorMessage -> {
            if (errorMessage != null && !errorMessage.isEmpty()) {
                tvError.setText(errorMessage);
                tvError.setVisibility(View.VISIBLE);
            } else {
                tvError.setVisibility(View.GONE);
            }
        });
    }
    
    private void setupClickListeners() {
        btnSearch.setOnClickListener(v -> searchFlight());
        
        // Also trigger search on Enter key
        etFlightNumber.setOnEditorActionListener((v, actionId, event) -> {
            searchFlight();
            return true;
        });
    }
    
    private void searchFlight() {
        String flightNumber = etFlightNumber.getText().toString().trim();
        
        if (TextUtils.isEmpty(flightNumber)) {
            tvError.setText(Constants.ERROR_INVALID_INPUT);
            tvError.setVisibility(View.VISIBLE);
            return;
        }
        
        // Clear error and trigger search
        tvError.setVisibility(View.GONE);
        viewModel.searchFlight(flightNumber);
    }
    
    private void navigateToResultActivity(Flight flight) {
        Intent intent = new Intent(MainActivity.this, ResultActivity.class);
        intent.putExtra(Constants.INTENT_FLIGHT_DATA, flight);
        startActivity(intent);
    }
}
