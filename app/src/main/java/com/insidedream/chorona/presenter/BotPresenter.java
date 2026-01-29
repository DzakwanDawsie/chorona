package com.insidedream.chorona.presenter;

import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;

import com.insidedream.chorona.callback.BotCallback;
import com.insidedream.chorona.contract.BotContract;
import com.insidedream.chorona.interactor.BotInteractor;
import com.insidedream.chorona.model.Message;

import java.util.List;

public class BotPresenter implements BotContract.Presenter {

    private BotContract.View view;
    private BotContract.Interactor interactor;

    public BotPresenter(AppCompatActivity target) {
        this.view = (BotContract.View) target;
        this.interactor = new BotInteractor(target);
    }

    @Override
    public void replyMessage(String stringMessage) {
        Message message = new Message();
        message.setMessage(stringMessage);
        message.setId("1");
        view.updateMessage(message);

        interactor.replyMessage(stringMessage, new BotCallback() {
            @Override
            public void onSuccess(List<Message> messages) {
                Log.d("WATSON", "DATA : "+messages);
                view.updateMessages(messages);
                view.resetInputMessage();
            }

            @Override
            public void onError(Throwable error) {

            }
        });
    }

    @Override
    public void welcomeMessage(){
        interactor.replyMessage("", new BotCallback() {
            @Override
            public void onSuccess(List<Message> messages) {
                view.updateMessages(messages);
                view.resetInputMessage();
            }

            @Override
            public void onError(Throwable error) {

            }
        });
    }
}
