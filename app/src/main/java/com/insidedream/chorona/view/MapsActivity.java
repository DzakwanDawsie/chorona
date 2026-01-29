package com.insidedream.chorona.view;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.util.Log;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.insidedream.chorona.R;
import com.insidedream.chorona.contract.MapsContract;
import com.insidedream.chorona.databinding.ActivityMapsBinding;
import com.insidedream.chorona.model.Attributes;
import com.insidedream.chorona.model.Corona;
import com.insidedream.chorona.presenter.MapsPresenter;
import com.insidedream.chorona.util.ActionBar;

import java.util.List;

public class MapsActivity extends AppCompatActivity implements MapsContract.View {

    private ActivityMapsBinding binding;
    private GoogleMap maps;
    private CoronaRecycleViewAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMapsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Setup toolbar dengan ActionBar custom
        ActionBar actionBar = new ActionBar(this, binding.toolbar);
        actionBar.show(true, true);
        actionBar.setTitle("Penyebaran Corona di Dunia", R.color.textDark);

        // Setup RecyclerView
        adapter = new CoronaRecycleViewAdapter(this);
        binding.rv.setLayoutManager(new LinearLayoutManager(this, RecyclerView.VERTICAL, false));
        binding.rv.setAdapter(adapter);

        // Presenter
        MapsContract.Presenter presenter = new MapsPresenter(this);
    }

    @Override
    public void initMaps(List<Attributes> attributes) {
        SupportMapFragment mapFragment = (SupportMapFragment)
                getSupportFragmentManager().findFragmentById(R.id.maps);

        if (mapFragment != null) {
            mapFragment.getMapAsync(new OnMapReadyCallback() {
                @Override
                public void onMapReady(GoogleMap googleMap) {
                    maps = googleMap;

                    // Tambahkan marker untuk setiap data corona
                    for (int i = 0; i < attributes.size(); i++) {
                        Corona corona = attributes.get(i).getCorona();
                        Log.d("MAPS", corona.getName());
                        LatLng latLng = new LatLng(corona.getLatitude(), corona.getLongitude());
                        maps.addMarker(new MarkerOptions()
                                        .position(latLng)
                                        .title(corona.getName()))
                                .setTag(i);
                    }

                    // Zoom default ke Indonesia
                    mapsZoomTo(-0.7893, 113.9213);

                    // Event klik marker
                    maps.setOnMarkerClickListener(marker -> {
                        int position = (int) marker.getTag();
                        binding.rv.smoothScrollToPosition(position);
                        return false;
                    });
                }
            });
        }
    }

    @Override
    public void mapsZoomTo(Double latitude, Double longitude) {
        LatLng indonesia = new LatLng(latitude, longitude);
        maps.moveCamera(CameraUpdateFactory.newLatLngZoom(indonesia, 4));
    }

    @Override
    public void getCoronaWorld(List<Attributes> attributes) {
        adapter.setAttributes(attributes);
    }
}
