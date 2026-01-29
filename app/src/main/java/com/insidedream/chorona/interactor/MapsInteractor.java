package com.insidedream.chorona.interactor;


import android.util.Log;

import com.insidedream.chorona.api.ApiCallback;
import com.insidedream.chorona.api.ApiClient;
import com.insidedream.chorona.api.ApiInterface;
import com.insidedream.chorona.contract.MapsContract;
import com.insidedream.chorona.model.Attributes;
import com.insidedream.chorona.model.Corona;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MapsInteractor implements MapsContract.Interactor {

    private ApiInterface api;

    public MapsInteractor() {
        this.api = ApiClient.getClient().create(ApiInterface.class);
    }

    @Override
    public void getCoronaWorld(ApiCallback.World callback) {
        Call<List<Attributes>> call = api.getCoronaWorld();
        call.enqueue(new Callback<List<Attributes>>() {
            @Override
            public void onResponse(Call<List<Attributes>> call, Response<List<Attributes>> response) {
                try {
                    callback.onSuccess(response.body());
                }catch (Exception e){
                    callback.onSuccess(new ArrayList<>());
                    callback.onError(e);
                }
            }

            @Override
            public void onFailure(Call<List<Attributes>> call, Throwable t) {
                callback.onSuccess(new ArrayList<>());
                callback.onError(t);
            }
        });

    }
}
