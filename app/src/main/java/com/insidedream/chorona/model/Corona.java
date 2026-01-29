package com.insidedream.chorona.model;

import com.google.gson.annotations.SerializedName;

public class Corona {
    @SerializedName(value = "name",alternate = {"Provinsi","Country_Region"})
    private String name;
    @SerializedName(value = "positif",alternate = {"Kasus_Posi","Confirmed"})
    private String positif;
    @SerializedName(value = "sembuh", alternate = {"Kasus_Semb","Recovered"})
    private String sembuh;
    @SerializedName(value = "meninggal", alternate = {"Kasus_Meni","Deaths"})
    private String meninggal;
    @SerializedName("Lat")
    private double latitude;
    @SerializedName("Long_")
    private double longitude;

    public String getName() {
        return name;
    }

    public String getPositif() {
        return positif;
    }

    public String getSembuh() {
        return sembuh;
    }

    public String getMeninggal() {
        return meninggal;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }
}
