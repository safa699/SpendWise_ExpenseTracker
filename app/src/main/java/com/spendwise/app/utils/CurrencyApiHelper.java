package com.spendwise.app.utils;

import android.os.Handler;
import android.os.Looper;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CurrencyApiHelper {
    public interface CurrencyCallback {
        void onSuccess(double usdRate, double eurRate, double gbpRate);
        void onError(String message);
    }

    private static final String API_URL = "https://open.er-api.com/v6/latest/PKR";

    public static void fetchExchangeRates(CurrencyCallback callback) {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        executor.execute(() -> {
            try {
                URL url = new URL(API_URL);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");
                conn.setConnectTimeout(5000);
                conn.setReadTimeout(5000);

                int responseCode = conn.getResponseCode();
                if (responseCode == HttpURLConnection.HTTP_OK) {
                    BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                    StringBuilder response = new StringBuilder();
                    String line;
                    while ((line = reader.readLine()) != null) {
                        response.append(line);
                    }
                    reader.close();

                    JSONObject json = new JSONObject(response.toString());
                    JSONObject rates = json.getJSONObject("rates");
                    
                    // Rates are based on 1 PKR. USD in PKR is 1 / rates.getDouble("USD")
                    double usdInPkr = 1.0 / rates.getDouble("USD");
                    double eurInPkr = 1.0 / rates.getDouble("EUR");
                    double gbpInPkr = 1.0 / rates.getDouble("GBP");

                    handler.post(() -> callback.onSuccess(usdInPkr, eurInPkr, gbpInPkr));
                } else {
                    handler.post(() -> callback.onError("Server response error: " + responseCode));
                }
            } catch (Exception e) {
                handler.post(() -> callback.onError("Offline or connection error: " + e.getMessage()));
            }
        });
    }
}
