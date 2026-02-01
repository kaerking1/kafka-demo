package com.example.consumer;

import com.example.dto.Message;
import com.example.factory.LogHandlerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class BatchKafkaConsumer {

    @Autowired
    private LogHandlerFactory logHandlerFactory;

    @KafkaListener(
            topics = "T-log",
            groupId = "kafka-demo-group",
            containerFactory = "batchKafkaListenerContainerFactory"
    )
    public void consumeBatch(List<Message<?>> messages) {
        System.out.println("[BatchKafkaConsumer] Received batch of " + messages.size() + " messages");
        
        // 按消息类型分组
        Map<String, List<Message<?>>> messagesByType = messages.stream()
                .collect(Collectors.groupingBy(Message::getType));
        
        // 批量处理每种类型的消息
        for (Map.Entry<String, List<Message<?>>> entry : messagesByType.entrySet()) {
            String logType = entry.getKey();
            List<Message<?>> typeMessages = entry.getValue();
            
            System.out.println("Processing batch of " + typeMessages.size() + " messages of type: " + logType);
            
            if (logHandlerFactory.hasHandler(logType)) {
                // 调用对应类型处理器的批量处理方法
                logHandlerFactory.getHandler(logType).batchHandle(typeMessages);
            } else {
                // 调用默认处理器的批量处理方法
                logHandlerFactory.getHandler("DEFAULT").batchHandle(typeMessages);
            }
        }
        
        System.out.println("[BatchKafkaConsumer] Batch processing completed");
    }
}
