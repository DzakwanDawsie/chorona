package com.insidedream.chorona.view;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import com.insidedream.chorona.R;
import com.insidedream.chorona.contract.ReportContract;
import com.insidedream.chorona.databinding.ActivityReportBinding;
import com.insidedream.chorona.model.Attributes;
import com.insidedream.chorona.model.Corona;
import com.insidedream.chorona.presenter.ReportPresenter;
import com.insidedream.chorona.util.ActionBar;

import java.util.ArrayList;
import java.util.List;

public class ReportActivity extends AppCompatActivity implements ReportContract.View {

    private ActivityReportBinding binding;
    private CoronaRecycleViewAdapter adapter;
    private ActionBar actionBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityReportBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        initActionBar();

        adapter = new CoronaRecycleViewAdapter();
        ReportContract.Presenter presenter = new ReportPresenter(this);

        binding.rv.setLayoutManager(new LinearLayoutManager(this, RecyclerView.VERTICAL, false));
        binding.rv.setAdapter(adapter);
    }

    private void initActionBar() {
        actionBar = new ActionBar(this, binding.toolbar);
        actionBar.show(true, true);
        actionBar.setTitle("Data corona di Indonesia", R.color.textDark);
        actionBar.setBackground(R.color.backgroundWhite);
    }

    @Override
    public void setCorona(Corona corona) {
        List<Attributes> coronas = new ArrayList<>();
        Attributes attributes = new Attributes();
        attributes.setCorona(corona);
        coronas.add(attributes);
        adapter.addAttributes(coronas);
    }

    @Override
    public void setCorona(List<Attributes> attributes) {
        adapter.addAttributes(attributes);
    }
}
