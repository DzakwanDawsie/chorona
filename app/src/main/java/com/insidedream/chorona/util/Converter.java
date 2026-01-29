package com.insidedream.chorona.util;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;

import androidx.core.content.ContextCompat;

import com.insidedream.chorona.R;
import com.insidedream.chorona.contract.HomeContract;

import java.util.Objects;

public class Converter {
    Context context;

    public void setContext(Context context){
        this.context = context;
    }

    public Integer toInteger(String string){
        return Integer.valueOf(string);
    }

    public String toString(int color){
        return "#"+Integer.toHexString(ContextCompat.getColor(context,color));
    }

    public Double toDouble(String string){
        return Double.valueOf(string);
    }

    public String removeComma(String string){
        return string.replace(",","");
    }

    public ColorDrawable toColorDrawable(int color){
        return new ColorDrawable(context.getColor(color));
    }

}
