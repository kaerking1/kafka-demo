package com.example.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public class Message<T> {
    private String type;
    private T payload;
    private LocalDateTime timestamp;
    private String messageId;

    public Message() {
        this.timestamp = LocalDateTime.now();
        this.messageId = UUID.randomUUID().toString();
    }

    public Message(String type, T payload) {
        this();
        this.type = type;
        this.payload = payload;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public T getPayload() {
        return payload;
    }

    public void setPayload(T payload) {
        this.payload = payload;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getMessageId() {
        return messageId;
    }

    public void setMessageId(String messageId) {
        this.messageId = messageId;
    }
}
