package com.insidedream.chorona.api;

import com.insidedream.chorona.model.Attributes;
import com.insidedream.chorona.model.Corona;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiInterface {
    @GET("/")
    Call<List<Attributes>> getCoronaWorld();

    @GET("indonesia")
    Call<List<Corona>> getCoronaIndonesia();

    @GET("indonesia/provinsi")
    Call<List<Attributes>> getCoronaProvinsi();
}
