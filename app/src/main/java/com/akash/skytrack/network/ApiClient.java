package com.akash.skytrack.network;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import java.util.concurrent.TimeUnit;

/**
 * Retrofit API Client - Singleton pattern
 * Configures and provides Retrofit instance for making API calls
 */
public class ApiClient {
    
    private static final String BASE_URL = "https://api.aviationstack.com/v1/";
    private static Retrofit retrofit = null;
    
    /**
     * Get Retrofit instance (singleton)
     * Creates new instance if null, otherwise returns existing one
     */
    public static Retrofit getRetrofitInstance() {
        if (retrofit == null) {
            // Create logging interceptor for debugging
            HttpLoggingInterceptor loggingInterceptor = new HttpLoggingInterceptor();
            loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
            
            // Configure OkHttpClient with timeouts and logging
            OkHttpClient okHttpClient = new OkHttpClient.Builder()
                .connectTimeout(30, TimeUnit.SECONDS)
                .readTimeout(30, TimeUnit.SECONDS)
                .writeTimeout(30, TimeUnit.SECONDS)
                .addInterceptor(loggingInterceptor)
                .build();
            
            // Build Retrofit instance
            retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .client(okHttpClient)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        }
        
        return retrofit;
    }
    
    /**
     * Get API Service instance
     * Convenience method to get ApiService directly
     */
    public static ApiService getApiService() {
        return getRetrofitInstance().create(ApiService.class);
    }
}
