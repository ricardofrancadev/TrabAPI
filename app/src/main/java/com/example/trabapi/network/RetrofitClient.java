package com.example.trabapi.network;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {
    // URL Corrigida: Terminando exatamente com a barra após o v1/
    private static final String BASE_URL = "https://6a1f7b5fb79eec0d6cf0cb54.mockapi.io/api/v1/";
    private static Retrofit retrofit = null;

    public static ProductApiService getApiService() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit.create(ProductApiService.class);
    }
}