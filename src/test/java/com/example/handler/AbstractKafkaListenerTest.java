package com.example.handler;

import com.example.dto.Message;
import com.example.dto.ApiLog;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * 测试 AbstractKafkaListener 抽象基类
 */
public class AbstractKafkaListenerTest {

    /**
     * 测试具体监听器实现
     */
    @Test
    public void testConcreteListener() {
        // 创建一个测试监听器实现
        TestListener testListener = new TestListener();
        
        // 创建测试消息
        Message<ApiLog> testMessage = new Message<>();
        testMessage.setType("TEST_TYPE");
        
        ApiLog apiLog = new ApiLog();
        apiLog.setPath("/test");
        apiLog.setMethod("GET");
        testMessage.setPayload(apiLog);
        
        // 测试单条消息处理
        testListener.handle(testMessage);
        assertTrue(testListener.isConsumeCalled());
        
        // 测试批量消息处理
        List<Message<?>> messages = Collections.singletonList(testMessage);
        testListener.batchHandle(messages);
        assertTrue(testListener.isBatchConsumeCalled());
    }

    /**
     * 测试监听器实现
     */
    private static class TestListener extends AbstractKafkaListener<ApiLog> {
        private boolean consumeCalled = false;
        private boolean batchConsumeCalled = false;

        @Override
        protected String getMessageType() {
            return "TEST_TYPE";
        }

        @Override
        protected void consume(Message<ApiLog> message) {
            consumeCalled = true;
            assertNotNull(message);
            assertNotNull(message.getPayload());
            assertEquals("/test", message.getPayload().getPath());
        }

        @Override
        protected void batchConsume(List<Message<ApiLog>> messages) {
            batchConsumeCalled = true;
            assertNotNull(messages);
            assertEquals(1, messages.size());
        }

        public boolean isConsumeCalled() {
            return consumeCalled;
        }

        public boolean isBatchConsumeCalled() {
            return batchConsumeCalled;
        }
    }
}
