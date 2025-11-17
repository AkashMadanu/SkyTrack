package com.akash.skytrack.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.akash.skytrack.model.Flight;
import com.akash.skytrack.repository.FlightRepository;

/**
 * FlightViewModel - Manages UI-related data
 * Survives configuration changes (e.g., screen rotation)
 */
public class FlightViewModel extends ViewModel {
    
    private final FlightRepository repository;
    
    // LiveData for flight information
    private final MutableLiveData<Flight> flightLiveData = new MutableLiveData<>();
    
    // LiveData for loading state
    private final MutableLiveData<Boolean> loadingLiveData = new MutableLiveData<>();
    
    // LiveData for error messages
    private final MutableLiveData<String> errorLiveData = new MutableLiveData<>();
    
    public FlightViewModel() {
        this.repository = new FlightRepository();
    }
    
    /**
     * Search for flight by flight number
     * 
     * @param flightNumber Flight IATA code
     */
    public void searchFlight(String flightNumber) {
        // Set loading state
        loadingLiveData.setValue(true);
        errorLiveData.setValue(null);
        
        // Call repository
        repository.getFlightStatus(flightNumber, new FlightRepository.FlightCallback() {
            @Override
            public void onSuccess(Flight flight) {
                loadingLiveData.postValue(false);
                flightLiveData.postValue(flight);
            }
            
            @Override
            public void onError(String errorMessage) {
                loadingLiveData.postValue(false);
                errorLiveData.postValue(errorMessage);
            }
        });
    }
    
    /**
     * Get LiveData for flight information
     * Activities observe this to get flight data
     */
    public LiveData<Flight> getFlightLiveData() {
        return flightLiveData;
    }
    
    /**
     * Get LiveData for loading state
     * Activities observe this to show/hide loading indicator
     */
    public LiveData<Boolean> getLoadingLiveData() {
        return loadingLiveData;
    }
    
    /**
     * Get LiveData for error messages
     * Activities observe this to display error messages
     */
    public LiveData<String> getErrorLiveData() {
        return errorLiveData;
    }
    
    /**
     * Clear error message
     */
    public void clearError() {
        errorLiveData.setValue(null);
    }
    
    @Override
    protected void onCleared() {
        super.onCleared();
        // Cleanup if needed
    }
}
