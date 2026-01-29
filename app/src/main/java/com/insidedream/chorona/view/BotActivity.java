package com.insidedream.chorona.view;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import android.content.Context;
import android.os.Bundle;
import android.view.View;

import com.insidedream.chorona.R;
import com.insidedream.chorona.contract.BotContract;
import com.insidedream.chorona.model.Message;
import com.insidedream.chorona.presenter.BotPresenter;
import com.insidedream.chorona.util.ActionBar;
import com.insidedream.chorona.util.Converter;
import com.insidedream.chorona.databinding.ActivityBotBinding;

import java.util.List;

public class BotActivity extends AppCompatActivity implements BotContract.View, View.OnClickListener {

    private ActivityBotBinding binding;
    private ChatRecycleViewAdapter adapter;
    private BotContract.Presenter presenter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Inisialisasi ViewBinding
        binding = ActivityBotBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Setup converter dan presenter
        Converter converter = new Converter();
        converter.setContext(this);
        presenter = new BotPresenter(this);
        presenter.welcomeMessage();

        initActionBar();
        initRecycle();

        // Listener tombol kirim
        binding.btnSend.setOnClickListener(this);
    }

    private void initActionBar() {
        ActionBar actionBar = new ActionBar(this, binding.toolbar);
        actionBar.show(true, true);
        actionBar.setTitle("Chorobot", R.color.textDark);
        actionBar.setBackground(R.color.backgroundWhite);
    }

    private void initRecycle() {
        adapter = new ChatRecycleViewAdapter(this);
        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        layoutManager.setStackFromEnd(true);
        binding.rv.setLayoutManager(layoutManager);
        binding.rv.setItemAnimator(new DefaultItemAnimator());
        binding.rv.setAdapter(adapter);
    }

    @Override
    public void resetInputMessage() {
        binding.edtMessage.setText("");
        binding.llLoading.setVisibility(View.GONE);
    }

    @Override
    public void onClick(View view) {
        if (view == binding.btnSend) {
            replyMessage(binding.edtMessage.getText().toString().trim());
        }
    }

    @Override
    public void replyMessage(String stringMessage) {
        presenter.replyMessage(stringMessage);
    }

    @Override
    public Context getContext() {
        return this;
    }

    @Override
    public void updateMessages(List<Message> messages) {
        adapter.updateMessages(messages);
        binding.rv.scrollToPosition(adapter.getItemCount() - 1);
    }

    @Override
    public void updateMessage(Message message) {
        adapter.updateMessage(message);
        binding.rv.scrollToPosition(adapter.getItemCount() - 1);
    }
}