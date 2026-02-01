package com.example.handler;

import com.example.dto.Message;
import com.example.dto.SystemLog;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 系统日志监听器，继承自 AbstractKafkaListener
 */
@Component
public class SystemLogListener extends AbstractKafkaListener<SystemLog> {

    public static final String LOG_TYPE = "SYSTEM_LOG";

    // 模拟MyBatis Mapper
    private SystemLogMapper systemLogMapper = new SystemLogMapper();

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
    protected void consume(Message<SystemLog> message) {
        System.out.println("[SystemLogListener] Consuming system log:");
        System.out.println("  Message ID: " + message.getMessageId());
        System.out.println("  Timestamp: " + message.getTimestamp());
        System.out.println("  Log Level: " + message.getPayload().getLevel());
        System.out.println("  Logger Name: " + message.getPayload().getLoggerName());
        System.out.println("  Log Message: " + message.getPayload().getMessage());
    }

    /**
     * 批量消息处理逻辑
     * @param messages 类型安全的消息列表
     */
    @Override
    protected void batchConsume(List<Message<SystemLog>> messages) {
        System.out.println("[SystemLogListener] Batch consuming " + messages.size() + " system logs:");
        
        // 提取系统日志数据并转换为实体对象
        List<SystemLogEntity> systemLogs = messages.stream()
                .map(message -> {
                    System.out.println("  - Processing message: " + message.getMessageId());
                    // 模拟转换为实体对象
                    SystemLogEntity entity = new SystemLogEntity();
                    entity.setMessageId(message.getMessageId());
                    entity.setType(message.getType());
                    entity.setLevel(message.getPayload().getLevel());
                    entity.setLoggerName(message.getPayload().getLoggerName());
                    entity.setMessage(message.getPayload().getMessage());
                    entity.setTimestamp(message.getTimestamp());
                    return entity;
                })
                .collect(Collectors.toList());
        
        // 使用MyBatis批量保存到数据库
        systemLogMapper.batchInsert(systemLogs);
        System.out.println("[SystemLogListener] Batch saved " + messages.size() + " system logs to database");
    }

    // 模拟MyBatis Mapper
    private static class SystemLogMapper {
        public void batchInsert(List<SystemLogEntity> systemLogs) {
            System.out.println("[Mock SystemLogMapper] Batch inserting " + systemLogs.size() + " system log entities:");
            for (SystemLogEntity entity : systemLogs) {
                System.out.println("  - Inserting entity: " + entity.getMessageId() + " (" + entity.getLevel() + ")");
            }
            System.out.println("[Mock SystemLogMapper] Batch insert completed");
        }
    }

    // 模拟系统日志实体类
    private static class SystemLogEntity {
        private String messageId;
        private String type;
        private String level;
        private String loggerName;
        private String message;
        private java.time.LocalDateTime timestamp;

        // Getters and Setters
        public String getMessageId() {
            return messageId;
        }

        public void setMessageId(String messageId) {
            this.messageId = messageId;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getLevel() {
            return level;
        }

        public void setLevel(String level) {
            this.level = level;
        }

        public String getLoggerName() {
            return loggerName;
        }

        public void setLoggerName(String loggerName) {
            this.loggerName = loggerName;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }

        public java.time.LocalDateTime getTimestamp() {
            return timestamp;
        }

        public void setTimestamp(java.time.LocalDateTime timestamp) {
            this.timestamp = timestamp;
        }
    }
}
