package com.insidedream.chorona.util;

import java.text.DecimalFormat;

public class Math {

    public double percent(int value,int max){
        double result =  ((double) value / (double) max) * 100;
        return Double.parseDouble(new DecimalFormat("##.##").format(result));
    }

}
