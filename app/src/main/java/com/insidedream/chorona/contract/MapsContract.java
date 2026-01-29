package com.insidedream.chorona.contract;

import com.insidedream.chorona.api.ApiCallback;
import com.insidedream.chorona.model.Attributes;

import java.util.List;

public interface MapsContract {
    interface View{
        void initMaps(List<Attributes> attributes);
        void mapsZoomTo(Double latitude,Double longitude);
        void getCoronaWorld(List<Attributes> attributes);
    }

    interface Presenter{
        void getCoronaWorld();
    }

    interface Interactor{
        void getCoronaWorld(ApiCallback.World callback);
    }

}
