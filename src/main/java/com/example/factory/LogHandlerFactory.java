package com.example.factory;

import com.example.handler.LogHandler;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class LogHandlerFactory {

    private final Map<String, LogHandler> handlerMap = new ConcurrentHashMap<>();

    public void registerHandler(String type, LogHandler handler) {
        handlerMap.put(type, handler);
    }

    public LogHandler getHandler(String type) {
        return handlerMap.get(type);
    }

    public boolean hasHandler(String type) {
        return handlerMap.containsKey(type);
    }
}
