package com.example.handler;

import com.example.dto.ApiLog;
import com.example.dto.Message;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

/**
 * API 日志监听器，继承自 AbstractKafkaListener
 */
@Component
public class ApiLogListener extends AbstractKafkaListener<ApiLog> {

    public static final String LOG_TYPE = "API_LOG";

    // 模拟MyBatis Mapper
    private ApiLogMapper apiLogMapper = new ApiLogMapper();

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
    protected void consume(Message<ApiLog> message) {
        System.out.println("[ApiLogListener] Consuming API log:");
        System.out.println("  Message ID: " + message.getMessageId());
        System.out.println("  Timestamp: " + message.getTimestamp());
        System.out.println("  API Path: " + message.getPayload().getPath());
        System.out.println("  API Method: " + message.getPayload().getMethod());
        System.out.println("  Status Code: " + message.getPayload().getStatusCode());
        System.out.println("  Execution Time: " + message.getPayload().getExecutionTime());
    }

    /**
     * 批量消息处理逻辑
     * @param messages 类型安全的消息列表
     */
    @Override
    protected void batchConsume(List<Message<ApiLog>> messages) {
        System.out.println("[ApiLogListener] Batch consuming " + messages.size() + " API logs:");
        
        // 提取API日志数据并转换为实体对象
        List<ApiLogEntity> apiLogs = messages.stream()
                .map(message -> {
                    System.out.println("  - Processing message: " + message.getMessageId());
                    // 模拟转换为实体对象
                    ApiLogEntity entity = new ApiLogEntity();
                    entity.setMessageId(message.getMessageId());
                    entity.setType(message.getType());
                    entity.setPath(message.getPayload().getPath());
                    entity.setMethod(message.getPayload().getMethod());
                    entity.setStatusCode(message.getPayload().getStatusCode());
                    entity.setExecutionTime(message.getPayload().getExecutionTime());
                    entity.setTimestamp(message.getTimestamp());
                    return entity;
                })
                .collect(Collectors.toList());
        
        // 使用MyBatis批量保存到数据库
        apiLogMapper.batchInsert(apiLogs);
        System.out.println("[ApiLogListener] Batch saved " + messages.size() + " API logs to database");
    }

    // 模拟MyBatis Mapper
    private static class ApiLogMapper {
        public void batchInsert(List<ApiLogEntity> apiLogs) {
            System.out.println("[Mock ApiLogMapper] Batch inserting " + apiLogs.size() + " API log entities:");
            for (ApiLogEntity entity : apiLogs) {
                System.out.println("  - Inserting entity: " + entity.getMessageId() + " (" + entity.getPath() + ")");
            }
            System.out.println("[Mock ApiLogMapper] Batch insert completed");
        }
    }

    // 模拟API日志实体类
    private static class ApiLogEntity {
        private String messageId;
        private String type;
        private String path;
        private String method;
        private int statusCode;
        private long executionTime;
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

        public String getPath() {
            return path;
        }

        public void setPath(String path) {
            this.path = path;
        }

        public String getMethod() {
            return method;
        }

        public void setMethod(String method) {
            this.method = method;
        }

        public int getStatusCode() {
            return statusCode;
        }

        public void setStatusCode(int statusCode) {
            this.statusCode = statusCode;
        }

        public long getExecutionTime() {
            return executionTime;
        }

        public void setExecutionTime(long executionTime) {
            this.executionTime = executionTime;
        }

        public java.time.LocalDateTime getTimestamp() {
            return timestamp;
        }

        public void setTimestamp(java.time.LocalDateTime timestamp) {
            this.timestamp = timestamp;
        }
    }
}
