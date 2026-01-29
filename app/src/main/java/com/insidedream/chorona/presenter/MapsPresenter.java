package com.insidedream.chorona.presenter;

import android.util.Log;

import com.insidedream.chorona.api.ApiCallback;
import com.insidedream.chorona.contract.MapsContract;
import com.insidedream.chorona.interactor.MapsInteractor;
import com.insidedream.chorona.model.Attributes;

import java.util.List;

public class MapsPresenter implements MapsContract.Presenter {

    private MapsContract.View view;
    private MapsContract.Interactor interactor;


    public MapsPresenter(MapsContract.View view) {
        this.view = view;
        this.interactor = new MapsInteractor();
        getCoronaWorld();
    }

    @Override
    public void getCoronaWorld() {
        interactor.getCoronaWorld(new ApiCallback.World() {
            @Override
            public void onSuccess(List<Attributes> attributes) {
                Log.d("RETROFIT", "CORONA : "+attributes.get(0).getCorona().getName());
                view.initMaps(attributes);
                view.getCoronaWorld(attributes);
            }

            @Override
            public void onError(Throwable throwable) {

            }
        });
    }
}
