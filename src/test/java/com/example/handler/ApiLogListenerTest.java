package com.example.handler;

import com.example.dto.Message;
import com.example.dto.ApiLog;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 测试 ApiLogListener
 */
public class ApiLogListenerTest {

    @Test
    public void testApiLogListener() {
        // 创建 ApiLogListener 实例
        ApiLogListener apiLogListener = new ApiLogListener();
        
        // 验证消息类型
        assertEquals("API_LOG", apiLogListener.getMessageType());
        
        // 创建测试消息
        Message<ApiLog> apiLogMessage = new Message<>();
        apiLogMessage.setType("API_LOG");
        
        ApiLog apiLog = new ApiLog();
        apiLog.setPath("/api/users");
        apiLog.setMethod("POST");
        apiLog.setStatusCode(200);
        apiLog.setExecutionTime(150);
        apiLogMessage.setPayload(apiLog);
        
        // 测试单条消息处理
        apiLogListener.handle(apiLogMessage);
        
        // 测试批量消息处理
        List<Message<?>> messages = Collections.singletonList(apiLogMessage);
        apiLogListener.batchHandle(messages);
    }
}
