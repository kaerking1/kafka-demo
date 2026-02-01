package com.example.handler;

import com.example.dto.Message;

import java.util.List;

public interface LogHandler {
    void handle(Message<?> message);
    void batchHandle(List<Message<?>> messages);
}
