package com.insidedream.chorona.view;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.anychart.APIlib;
import com.anychart.AnyChart;
import com.anychart.AnyChartView;
import com.anychart.chart.common.dataentry.DataEntry;
import com.anychart.chart.common.dataentry.ValueDataEntry;
import com.anychart.charts.Cartesian;
import com.anychart.charts.Pie;
import com.anychart.data.Mapping;
import com.anychart.data.Set;
import com.insidedream.chorona.R;
import com.insidedream.chorona.contract.HomeContract;
import com.insidedream.chorona.databinding.ActivityHomeBinding;
import com.insidedream.chorona.model.Attributes;
import com.insidedream.chorona.model.Corona;
import com.insidedream.chorona.presenter.HomePresenter;
import com.insidedream.chorona.util.Converter;
import com.insidedream.chorona.util.CustomDataEntry;
import com.insidedream.chorona.util.Math;

import java.util.ArrayList;
import java.util.List;

public class HomeActivity extends AppCompatActivity implements HomeContract.View, View.OnClickListener {

    private ActivityHomeBinding binding;
    private HomeContract.Presenter presenter;
    private Converter converter;
    private Math math;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityHomeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        presenter = new HomePresenter(this);
        converter = new Converter();
        converter.setContext(this);
        math = new Math();

        // Click listeners
        binding.llReport.setOnClickListener(this);
        binding.llPeta.setOnClickListener(this);
        binding.llTelusuri.setOnClickListener(this);
        binding.llPeriksa.setOnClickListener(this);
    }

    @Override
    public void getCoronaIndonesia(Corona corona) {
        APIlib.getInstance().setActiveAnyChartView(binding.chartId);
        Pie pie = AnyChart.pie();

        int dataPositif = converter.toInteger(converter.removeComma(corona.getPositif()));
        int dataSembuh = converter.toInteger(converter.removeComma(corona.getSembuh()));
        int dataMeninggal = converter.toInteger(converter.removeComma(corona.getMeninggal()));
        int dataPerawatan = dataPositif - (dataSembuh + dataMeninggal);

        double percentSembuh = math.percent(dataSembuh, dataPositif);
        double percentMeninggal = math.percent(dataMeninggal, dataPositif);
        double percentPerawatan = math.percent(dataPerawatan, dataPositif);

        List<DataEntry> data = new ArrayList<>();
        data.add(new ValueDataEntry("Sembuh", dataSembuh));
        data.add(new ValueDataEntry("Meninggal", dataMeninggal));
        data.add(new ValueDataEntry("Dalam Perawatan", dataPerawatan));

        pie.data(data);
        pie.innerRadius("70%");
        pie.palette(new String[]{"#69F0AE", "#FF5252", "#FFAB40"});
        binding.chartId.setChart(pie);

        binding.txtSembuh.setText(percentSembuh + "%");
        binding.txtMeninggal.setText(percentMeninggal + "%");
        binding.txtPerawatan.setText(percentPerawatan + "%");
    }

    @Override
    public void getCoronaProvinsi(List<Attributes> attributes) {
        APIlib.getInstance().setActiveAnyChartView(binding.chartProv);
        Cartesian cartesian = AnyChart.column();

        List<DataEntry> data = new ArrayList<>();
        for (Attributes attr : attributes) {
            Corona corona = attr.getCorona();
            int dataPositif = converter.toInteger(converter.removeComma(corona.getPositif()));
            int dataSembuh = converter.toInteger(converter.removeComma(corona.getSembuh()));
            int dataMeninggal = converter.toInteger(converter.removeComma(corona.getMeninggal()));
            int dataPerawatan = dataPositif - (dataSembuh + dataMeninggal);
            data.add(new CustomDataEntry(corona.getName(), dataPerawatan, dataSembuh, dataMeninggal));
        }

        Set set = Set.instantiate();
        set.data(data);
        Mapping mapSembuh = set.mapAs("{ x: 'x', value: 'sembuh' }");
        Mapping mapPerawatan = set.mapAs("{ x: 'x', value: 'perawatan' }");
        Mapping mapMeninggal = set.mapAs("{ x: 'x', value: 'meninggal' }");

        cartesian.column(mapPerawatan).name("Dalam Perawatan").color("#FFAB40");
        cartesian.column(mapSembuh).name("Sembuh").color("#69F0AE");
        cartesian.column(mapMeninggal).name("Meninggal").color("#FF5252");

        cartesian.xAxis(true);
        cartesian.yAxis(true);
        cartesian.legend(true);
        cartesian.yGrid(true).yMinorGrid(true);
        cartesian.tooltip().titleFormat("{%SeriesName} ({%x})");
        cartesian.xScroller(true);
        cartesian.xZoom().setTo(0, 0.1);

        binding.chartProv.setChart(cartesian);
    }

    @Override
    public void onClick(View view) {
        if (view == binding.llReport)
            startActivity(new Intent(this, ReportActivity.class));
        if (view == binding.llPeta)
            startActivity(new Intent(this, MapsActivity.class));
        if (view == binding.llTelusuri)
            startActivity(new Intent(this, KnowledgeActivity.class));
        if (view == binding.llPeriksa)
            startActivity(new Intent(this, BotActivity.class));
    }
}