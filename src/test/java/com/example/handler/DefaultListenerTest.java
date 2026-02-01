package com.example.handler;

import com.example.dto.Message;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 测试 DefaultListener
 */
public class DefaultListenerTest {

    @Test
    public void testDefaultListener() {
        // 创建 DefaultListener 实例
        DefaultListener defaultListener = new DefaultListener();
        
        // 验证消息类型
        assertEquals("DEFAULT", defaultListener.getMessageType());
        
        // 创建测试消息
        Message<Object> unknownMessage = new Message<>();
        unknownMessage.setType("UNKNOWN_TYPE");
        unknownMessage.setPayload("Unknown message content");
        
        // 测试单条消息处理
        defaultListener.handle(unknownMessage);
        
        // 测试批量消息处理
        List<Message<?>> messages = Collections.singletonList(unknownMessage);
        defaultListener.batchHandle(messages);
    }
}
