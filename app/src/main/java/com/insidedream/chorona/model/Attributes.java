package com.insidedream.chorona.model;

import com.google.gson.annotations.SerializedName;

public class Attributes {
    @SerializedName("attributes")
    private Corona corona;

    public Corona getCorona() {
        return corona;
    }

    public void setCorona(Corona corona) {
        this.corona = corona;
    }
}
