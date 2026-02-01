package com.example.handler;

import com.example.dto.Message;
import com.example.dto.SystemLog;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 测试 SystemLogListener
 */
public class SystemLogListenerTest {

    @Test
    public void testSystemLogListener() {
        // 创建 SystemLogListener 实例
        SystemLogListener systemLogListener = new SystemLogListener();
        
        // 验证消息类型
        assertEquals("SYSTEM_LOG", systemLogListener.getMessageType());
        
        // 创建测试消息
        Message<SystemLog> systemLogMessage = new Message<>();
        systemLogMessage.setType("SYSTEM_LOG");
        
        SystemLog systemLog = new SystemLog();
        systemLog.setLevel("INFO");
        systemLog.setLoggerName("com.example.service.UserService");
        systemLog.setMessage("User logged in successfully");
        systemLogMessage.setPayload(systemLog);
        
        // 测试单条消息处理
        systemLogListener.handle(systemLogMessage);
        
        // 测试批量消息处理
        List<Message<?>> messages = Collections.singletonList(systemLogMessage);
        systemLogListener.batchHandle(messages);
    }
}
