package com.insidedream.chorona.contract;

import android.content.Context;

import com.insidedream.chorona.callback.BotCallback;
import com.insidedream.chorona.model.Message;

import java.util.List;

public interface BotContract {
    interface View{
        void replyMessage(String message);
        Context getContext();
        void updateMessages(List<Message> messages);
        void updateMessage(Message message);
        void resetInputMessage();
    }

    interface Presenter{
        void replyMessage(String message);
        void welcomeMessage();
    }

    interface Interactor{
        void replyMessage(String mesage, BotCallback callback);
    }
}
