package com.insidedream.chorona.callback;

import com.insidedream.chorona.model.Message;

import java.util.List;

public interface BotCallback {
    void onSuccess(List<Message> messages);
    void onError(Throwable error);
}
