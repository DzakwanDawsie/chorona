package com.insidedream.chorona.presenter;

import com.insidedream.chorona.api.ApiCallback;
import com.insidedream.chorona.contract.ReportContract;
import com.insidedream.chorona.interactor.ReportInteractor;
import com.insidedream.chorona.model.Attributes;
import com.insidedream.chorona.model.Corona;

import java.util.List;

public class ReportPresenter implements ReportContract.Presenter {

    private ReportContract.View view;
    private ReportContract.Interactor interactor;

    public ReportPresenter(ReportContract.View view) {
        this.view = view;
        this.interactor = new ReportInteractor();
        this.getCorona();
    }

    @Override
    public void getCorona() {
        interactor.getCoronaIndonesia(new ApiCallback.Indonesia() {
            @Override
            public void onSuccess(Corona corona) {
                view.setCorona(corona);
            }

            @Override
            public void onError(Throwable throwable) {

            }
        });

        interactor.getCoronaProvinsi(new ApiCallback.Province() {
            @Override
            public void onSuccess(List<Attributes> attributes) {
                view.setCorona(attributes);
            }

            @Override
            public void onError(Throwable throwable) {

            }
        });
    }
}
