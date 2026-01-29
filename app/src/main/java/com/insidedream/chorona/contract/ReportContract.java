package com.insidedream.chorona.contract;

import com.insidedream.chorona.api.ApiCallback;
import com.insidedream.chorona.model.Attributes;
import com.insidedream.chorona.model.Corona;

import java.util.List;

public interface ReportContract {
    interface View{
        void setCorona(Corona corona);
        void setCorona(List<Attributes> attributes);
    }

    interface Presenter{
        void getCorona();
    }

    interface Interactor{
        void getCoronaIndonesia(ApiCallback.Indonesia callback);
        void getCoronaProvinsi(ApiCallback.Province callback);
    }
}
