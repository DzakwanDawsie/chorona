package com.insidedream.chorona.contract;

import com.insidedream.chorona.api.ApiCallback;
import com.insidedream.chorona.model.Attributes;
import com.insidedream.chorona.model.Corona;

import java.util.List;

public interface HomeContract {
    interface View{
        void getCoronaIndonesia(Corona corona);
        void getCoronaProvinsi(List<Attributes> attributes);
    }

    interface Interactor{
        void getCoronaIndonesia(ApiCallback.Indonesia callback);
        void getCoronaProvinsi(ApiCallback.Province callback);

    }

    interface Presenter{
        void getCoronaIndonesia();
        void getCoronaProvinsi();
    }
}
