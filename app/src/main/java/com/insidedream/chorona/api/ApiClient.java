package com.insidedream.chorona.api;

import java.lang.annotation.Retention;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiClient {
    private static final String URL = "https://api.kawalcorona.com/";
    private static Retrofit retrofit = null;

    public static Retrofit getClient(){
        if (retrofit == null){
            retrofit = new Retrofit.Builder()
                       .baseUrl(URL)
                       .addConverterFactory(GsonConverterFactory.create())
                       .build();
        }

        return retrofit;
    }
}
