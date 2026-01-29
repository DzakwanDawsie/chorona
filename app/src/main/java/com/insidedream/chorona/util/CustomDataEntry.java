package com.insidedream.chorona.util;

import com.anychart.chart.common.dataentry.DataEntry;

public class CustomDataEntry extends DataEntry {

    public CustomDataEntry(String x, Number perawatan, Number sembuh, Number meninggal) {
        setValue("x", x);
        setValue("perawatan", perawatan);
        setValue("sembuh", sembuh);
        setValue("meninggal", meninggal);
    }

}
