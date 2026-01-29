package com.insidedream.chorona.view;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.insidedream.chorona.contract.MapsContract;
import com.insidedream.chorona.databinding.ItemCoronaBinding;
import com.insidedream.chorona.model.Attributes;
import com.insidedream.chorona.model.Corona;
import com.insidedream.chorona.util.Converter;

import java.util.ArrayList;
import java.util.List;

public class CoronaRecycleViewAdapter extends RecyclerView.Adapter<CoronaRecycleViewAdapter.ViewHolder> {

    private final MapsContract.View viewMaps;
    private final List<Attributes> attributes;
    private final Converter converter;

    // Constructor tanpa parameter
    public CoronaRecycleViewAdapter() {
        this.viewMaps = null;
        this.attributes = new ArrayList<>();
        this.converter = new Converter();
    }

    // Constructor dengan MapsContract.View
    public CoronaRecycleViewAdapter(MapsContract.View view) {
        this.viewMaps = view;
        this.attributes = new ArrayList<>();
        this.converter = new Converter();
    }

    public List<Attributes> getAttributes() {
        return attributes;
    }

    public void setAttributes(List<Attributes> attributes) {
        this.attributes.clear();
        this.attributes.addAll(attributes);
        notifyDataSetChanged();
    }

    public void addAttributes(List<Attributes> attributes) {
        this.attributes.addAll(attributes);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemCoronaBinding binding = ItemCoronaBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false
        );
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Corona corona = attributes.get(position).getCorona();

        String name = corona.getName();
        int confirmed = converter.toInteger(converter.removeComma(corona.getPositif()));
        int recovery = converter.toInteger(converter.removeComma(corona.getSembuh()));
        int death = converter.toInteger(converter.removeComma(corona.getMeninggal()));
        int active = confirmed - (recovery + death);

        holder.binding.txtName.setText(name + " (" + confirmed + ")");
        holder.binding.txtRecovery.setText("Sembuh : " + recovery);
        holder.binding.txtActive.setText("Dalam Perawatan : " + active);
        holder.binding.txtDeath.setText("Meninggal : " + death);

        if (viewMaps != null) {
            holder.binding.getRoot().setOnClickListener(v ->
                    viewMaps.mapsZoomTo(corona.getLatitude(), corona.getLongitude())
            );
        }
    }

    @Override
    public int getItemCount() {
        return attributes.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final ItemCoronaBinding binding;

        ViewHolder(@NonNull ItemCoronaBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}