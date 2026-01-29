package com.insidedream.chorona.view;

import android.content.Context;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.airbnb.paris.Paris;
import com.ibm.watson.assistant.v2.model.DialogNodeOutputOptionsElement;
import com.insidedream.chorona.R;
import com.insidedream.chorona.contract.BotContract;
import com.insidedream.chorona.databinding.ItemChatBotBinding;
import com.insidedream.chorona.databinding.ItemChatSelfBinding;
import com.insidedream.chorona.model.Message;

import java.util.ArrayList;
import java.util.List;

public class ChatRecycleViewAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private static final int SELF = 100;
    private Context context;
    private final List<Message> messages;
    private final BotContract.View view;

    public ChatRecycleViewAdapter(BotContract.View view) {
        this.view = view;
        this.messages = new ArrayList<>();
    }

    public void updateMessages(List<Message> messages) {
        this.messages.addAll(messages);
        notifyDataSetChanged();
    }

    public void updateMessage(Message message) {
        this.messages.add(message);
        notifyDataSetChanged();
    }

    @Override
    public int getItemViewType(int position) {
        Message message = messages.get(position);
        if (message.getId() != null && message.getId().equals("1")) {
            return SELF;
        }
        return position;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        context = parent.getContext();
        LayoutInflater inflater = LayoutInflater.from(context);

        if (viewType == SELF) {
            ItemChatSelfBinding binding = ItemChatSelfBinding.inflate(inflater, parent, false);
            return new SelfViewHolder(binding);
        } else {
            ItemChatBotBinding binding = ItemChatBotBinding.inflate(inflater, parent, false);
            return new BotViewHolder(binding);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        Message message = messages.get(position);

        if (holder instanceof SelfViewHolder) {
            ((SelfViewHolder) holder).bind(message);
        } else if (holder instanceof BotViewHolder) {
            ((BotViewHolder) holder).bind(message, view, context);
        }
    }

    @Override
    public int getItemCount() {
        return messages.size();
    }

    // ViewHolder untuk pesan user
    static class SelfViewHolder extends RecyclerView.ViewHolder {
        private final ItemChatSelfBinding binding;

        SelfViewHolder(ItemChatSelfBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(Message message) {
            binding.txtMessage.setText(Html.fromHtml(message.getMessage()));
        }
    }

    // ViewHolder untuk pesan bot
    static class BotViewHolder extends RecyclerView.ViewHolder {
        private final ItemChatBotBinding binding;

        BotViewHolder(ItemChatBotBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(Message message, BotContract.View view, Context context) {
            switch (message.getType()) {
                case TEXT:
                    binding.txtMessage.setVisibility(View.VISIBLE);
                    binding.containerOption.setVisibility(View.GONE);
                    binding.txtMessage.setText(Html.fromHtml(message.getMessage()));
                    break;

                case OPTION:
                    binding.txtMessage.setVisibility(View.GONE);
                    binding.containerOption.setVisibility(View.VISIBLE);
                    binding.containerOption.removeAllViews();

                    List<DialogNodeOutputOptionsElement> options = message.getOptions();
                    for (DialogNodeOutputOptionsElement option : options) {
                        TextView textView = new TextView(context);
                        textView.setText(option.getLabel());
                        Paris.style(textView).apply(R.style.BotOption);
                        textView.setOnClickListener(v ->
                                view.replyMessage(textView.getText().toString().trim())
                        );
                        binding.containerOption.addView(textView);
                    }
                    break;
            }
        }
    }
}