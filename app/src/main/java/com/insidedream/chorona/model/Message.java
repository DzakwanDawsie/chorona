package com.insidedream.chorona.model;

import com.ibm.watson.assistant.v2.model.DialogNodeOutputOptionsElement;
import com.ibm.watson.assistant.v2.model.RuntimeResponseGeneric;

import java.io.Serializable;
import java.util.List;

public class Message implements Serializable {
    String id,message,url,title,description;
    List<DialogNodeOutputOptionsElement> options;
    Type type;

    public Message() {
        this.type = Type.TEXT;
    }

    public Message(RuntimeResponseGeneric r) {
        this.message = "";
        this.title = r.title();
        this.description = r.description();
        this.id = "2";
        this.options = r.options();
        this.type = Type.OPTION;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<DialogNodeOutputOptionsElement> getOptions() {
        return options;
    }

    public String getUrl() {
        return url;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public Type getType() {
        return type;
    }

    public enum Type {
        TEXT,
        IMAGE,
        OPTION
    }
}
