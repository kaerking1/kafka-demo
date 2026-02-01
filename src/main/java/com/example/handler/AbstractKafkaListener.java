package com.example.handler;

import com.example.dto.Message;
import com.example.factory.LogHandlerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Kafka 消息监听器抽象基类，类似 RocketMQ 的 AbstractListener
 * @param <T> 消息 payload 类型
 */
@Component
public abstract class AbstractKafkaListener<T> implements LogHandler {

    @Autowired
    private LogHandlerFactory logHandlerFactory;

    /**
     * 获取消息类型标识
     * @return 消息类型
     */
    protected abstract String getMessageType();

    /**
     * 具体消息处理逻辑
     * @param message 类型安全的消息对象
     */
    protected abstract void consume(Message<T> message);

    /**
     * 批量消息处理逻辑
     * @param messages 类型安全的消息列表
     */
    protected abstract void batchConsume(List<Message<T>> messages);

    /**
     * 注册到处理器工厂
     */
    @PostConstruct
    public void init() {
        logHandlerFactory.registerHandler(getMessageType(), this);
        System.out.println("[AbstractKafkaListener] Registered listener for type: " + getMessageType());
    }

    /**
     * 实现 LogHandler 接口的 handle 方法
     * 处理类型转换并调用具体的 consume 方法
     * @param message 消息对象
     */
    @Override
    @SuppressWarnings("unchecked")
    public void handle(Message<?> message) {
        try {
            consume((Message<T>) message);
        } catch (ClassCastException e) {
            System.err.println("[AbstractKafkaListener] Class cast exception for message type: " + message.getType());
            e.printStackTrace();
        }
    }

    /**
     * 实现 LogHandler 接口的 batchHandle 方法
     * 处理类型转换并调用具体的 batchConsume 方法
     * @param messages 消息列表
     */
    @Override
    @SuppressWarnings("unchecked")
    public void batchHandle(List<Message<?>> messages) {
        try {
            List<Message<T>> typedMessages = messages.stream()
                    .map(msg -> (Message<T>) msg)
                    .collect(Collectors.toList());
            batchConsume(typedMessages);
        } catch (ClassCastException e) {
            System.err.println("[AbstractKafkaListener] Class cast exception during batch processing");
            e.printStackTrace();
        }
    }
}
