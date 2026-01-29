package com.insidedream.chorona.view;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;

import com.insidedream.chorona.R;
import com.insidedream.chorona.databinding.ActivityKnowledgeBinding;
import com.insidedream.chorona.util.ActionBar;

public class KnowledgeActivity extends AppCompatActivity implements View.OnClickListener {

    private ActivityKnowledgeBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityKnowledgeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Inisialisasi ActionBar custom
        ActionBar actionBar = new ActionBar(this, binding.toolbar);
        actionBar.show(true, true);
        actionBar.setTitle("Telusuri", R.color.textDark);
        actionBar.setBackground(R.color.backgroundWhite);

        // Pasang listener untuk tombol telepon
        binding.llTelp1.setOnClickListener(this);
        binding.llTelp2.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        if (view == binding.llTelp1) {
            startActivity(new Intent(Intent.ACTION_DIAL)
                    .setData(Uri.parse("tel:119")));
        }
        if (view == binding.llTelp2) {
            startActivity(new Intent(Intent.ACTION_DIAL)
                    .setData(Uri.parse("tel:0215210411")));
        }
    }
}