package com.insidedream.chorona.presenter;

import com.insidedream.chorona.api.ApiCallback;
import com.insidedream.chorona.contract.HomeContract;
import com.insidedream.chorona.interactor.HomeInteractor;
import com.insidedream.chorona.model.Attributes;
import com.insidedream.chorona.model.Corona;

import java.util.List;

public class HomePresenter implements HomeContract.Presenter {

    private HomeContract.View view;
    private HomeContract.Interactor interactor;

    public HomePresenter(HomeContract.View view) {
        this.view = view;
        this.interactor = new HomeInteractor();

        getCoronaIndonesia();
        getCoronaProvinsi();
    }

    @Override
    public void getCoronaIndonesia() {
        interactor.getCoronaIndonesia(new ApiCallback.Indonesia() {
            @Override
            public void onSuccess(Corona result) {
                view.getCoronaIndonesia(result);
            }

            @Override
            public void onError(Throwable throwable) {

            }
        });

    }

    @Override
    public void getCoronaProvinsi() {
        interactor.getCoronaProvinsi(new ApiCallback.Province() {
            @Override
            public void onSuccess(List<Attributes> results) {
                view.getCoronaProvinsi(results);
            }

            @Override
            public void onError(Throwable throwable) {

            }
        });

    }
}
