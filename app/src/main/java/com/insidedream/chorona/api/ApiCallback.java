package com.insidedream.chorona.api;

import com.insidedream.chorona.model.Attributes;
import com.insidedream.chorona.model.Corona;

import java.util.List;

public interface ApiCallback {
    interface Indonesia {
        void onSuccess(Corona corona);
        void onError(Throwable throwable);
    }

    interface Province {
        void onSuccess(List<Attributes> attributes);
        void onError(Throwable throwable);
    }

    interface World {
        void onSuccess(List<Attributes> attributes);
        void onError(Throwable throwable);
    }

}
