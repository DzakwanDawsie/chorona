package com.insidedream.chorona.interactor;

import android.app.Activity;
import android.content.Context;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;

import com.ibm.cloud.sdk.core.http.Response;
import com.ibm.cloud.sdk.core.security.IamAuthenticator;
import com.ibm.watson.assistant.v2.Assistant;
import com.ibm.watson.assistant.v2.model.CreateSessionOptions;
import com.ibm.watson.assistant.v2.model.MessageInput;
import com.ibm.watson.assistant.v2.model.MessageOptions;
import com.ibm.watson.assistant.v2.model.MessageResponse;
import com.ibm.watson.assistant.v2.model.RuntimeResponseGeneric;
import com.ibm.watson.assistant.v2.model.SessionResponse;
import com.insidedream.chorona.R;
import com.insidedream.chorona.callback.BotCallback;
import com.insidedream.chorona.contract.BotContract;
import com.insidedream.chorona.model.Message;

import java.util.ArrayList;
import java.util.List;

public class BotInteractor implements BotContract.Interactor {

    private Assistant assistant;
    private Response<SessionResponse> assistantSession;
    private List<Message> messages;
    private Context context;
    private AppCompatActivity activity;

    public BotInteractor(AppCompatActivity target) {
        this.context = target;
        this.activity = target;
        this.messages = new ArrayList<>();
        createService();
    }

    private void createService(){
        assistant = new Assistant("2020-04-01", new IamAuthenticator(context.getString(R.string.assistant_api_key)));
        assistant.setServiceUrl(context.getString(R.string.assistant_url));
    }

    @Override
    public void replyMessage(String message, BotCallback callback){
        Thread thread = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    if (assistantSession == null){
                        CreateSessionOptions options = new CreateSessionOptions.Builder(context.getString(R.string.assistant_id)).build();
                        assistantSession =  assistant.createSession(options).execute();
                    }

                    MessageInput input = new MessageInput.Builder()
                            .text(message)
                            .build();

                    MessageOptions options = new MessageOptions.Builder(context.getString(R.string.assistant_id),assistantSession.getResult().getSessionId())
                            .input(input)
                            .build();

                    Response<MessageResponse> response = assistant.message(options).execute();
                    Log.d("WATSON_RESPONSE", "DATA : "+response);
                    if (response.getResult().getOutput() != null && !response.getResult().getOutput().getGeneric().isEmpty()){
                        List<RuntimeResponseGeneric> responses = response.getResult().getOutput().getGeneric();
                        for (RuntimeResponseGeneric r : responses) {
                            Log.d("WATSON_ROW", "DATA : "+r);
                            Message outMessage;
                            switch (r.responseType()) {
                                case "text":
                                    outMessage = new Message();
                                    outMessage.setMessage(r.text());
                                    outMessage.setId("2");

                                    Log.d("MESSAGE", "DATA : "+outMessage);
                                    Log.d("MESSAGE", "DATA : "+outMessage.getMessage());
                                    messages.add(outMessage);
                                    break;

                                case "option":
                                    outMessage = new Message(r);
                                    messages.add(outMessage);
                                    break;
                                default:
                                    Log.e("Error", "Unhandled message type");
                            }
                        }
                        activity.runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                callback.onSuccess(messages);
                                messages.clear();
                            }
                        });
                    }
                }catch (Exception e){
                    Log.d("WATSON_ERROR", "error : "+e);
                }
            }
        });
        thread.start();
    }
}
