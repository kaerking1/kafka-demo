package com.example.factory;

import com.example.handler.LogHandler;
import com.example.handler.DefaultListener;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 测试 LogHandlerFactory
 */
public class LogHandlerFactoryTest {

    @Test
    public void testLogHandlerFactory() {
        // 创建 LogHandlerFactory 实例
        LogHandlerFactory factory = new LogHandlerFactory();
        
        // 创建一个测试处理器
        LogHandler testHandler = new DefaultListener();
        
        // 注册处理器
        factory.registerHandler("TEST_TYPE", testHandler);
        
        // 验证处理器注册成功
        assertTrue(factory.hasHandler("TEST_TYPE"));
        
        // 获取处理器
        LogHandler retrievedHandler = factory.getHandler("TEST_TYPE");
        assertNotNull(retrievedHandler);
        assertEquals(testHandler, retrievedHandler);
        
        // 验证不存在的处理器
        assertFalse(factory.hasHandler("NON_EXISTENT_TYPE"));
        assertNull(factory.getHandler("NON_EXISTENT_TYPE"));
    }
}
