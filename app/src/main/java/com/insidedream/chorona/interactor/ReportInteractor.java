package com.insidedream.chorona.interactor;

import com.insidedream.chorona.api.ApiCallback;
import com.insidedream.chorona.api.ApiClient;
import com.insidedream.chorona.api.ApiInterface;
import com.insidedream.chorona.contract.ReportContract;
import com.insidedream.chorona.model.Attributes;
import com.insidedream.chorona.model.Corona;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ReportInteractor implements ReportContract.Interactor {
    private ApiInterface api;

    public ReportInteractor() {
        this.api = ApiClient.getClient().create(ApiInterface.class);
    }

    @Override
    public void getCoronaIndonesia(ApiCallback.Indonesia callback) {
        Call<List<Corona>> call = api.getCoronaIndonesia();
        call.enqueue(new Callback<List<Corona>>() {
            @Override
            public void onResponse(Call<List<Corona>> call, Response<List<Corona>> response) {
                try {
                    callback.onSuccess(response.body().get(0));
                }catch (Exception e){
                    callback.onSuccess(new Corona());
                    callback.onError(e);
                }
            }

            @Override
            public void onFailure(Call<List<Corona>> call, Throwable t) {
                callback.onSuccess(new Corona());
                callback.onError(t);
            }
        });
    }

    @Override
    public void getCoronaProvinsi(ApiCallback.Province callback) {
        Call<List<Attributes>> call = api.getCoronaProvinsi();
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
