package com.example.handler;

import com.example.dto.Message;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 默认日志监听器，继承自 AbstractKafkaListener
 * 用于处理所有未知类型的消息
 */
@Component
public class DefaultListener extends AbstractKafkaListener<Object> {

    public static final String LOG_TYPE = "DEFAULT";

    /**
     * 获取消息类型标识
     * @return 消息类型
     */
    @Override
    protected String getMessageType() {
        return LOG_TYPE;
    }

    /**
     * 具体消息处理逻辑
     * @param message 类型安全的消息对象
     */
    @Override
    protected void consume(Message<Object> message) {
        System.out.println("[DefaultListener] Consuming unknown log type:");
        System.out.println("  Message ID: " + message.getMessageId());
        System.out.println("  Timestamp: " + message.getTimestamp());
        System.out.println("  Log Type: " + message.getType());
        System.out.println("  Log Data: " + message.getPayload());
    }

    /**
     * 批量消息处理逻辑
     * @param messages 类型安全的消息列表
     */
    @Override
    protected void batchConsume(List<Message<Object>> messages) {
        System.out.println("[DefaultListener] Batch consuming " + messages.size() + " unknown log types:");
        
        // 处理未知类型的日志
        for (Message<Object> message : messages) {
            System.out.println("  - Processing message: " + message.getMessageId() + " (Type: " + message.getType() + ")");
        }
        
        // 这里可以实现默认批量处理逻辑
        System.out.println("[DefaultListener] Batch processed " + messages.size() + " unknown log types");
    }
}
