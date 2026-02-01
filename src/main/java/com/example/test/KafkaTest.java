package com.example.test;

import com.example.dto.ApiLog;
import com.example.dto.Message;
import com.example.dto.SystemLog;
import com.example.handler.ApiLogListener;
import com.example.handler.SystemLogListener;
import com.example.service.KafkaProducerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
public class KafkaTest implements CommandLineRunner {

    @Autowired
    private KafkaProducerService kafkaProducerService;

    @Override
    public void run(String... args) throws Exception {
        // 创建API日志
        ApiLog apiLog = new ApiLog();
        apiLog.setPath("/api/users");
        apiLog.setMethod("GET");
        apiLog.setStatusCode(200);
        apiLog.setExecutionTime(150);
        apiLog.setRequestBody("{}");
        apiLog.setResponseBody("{\"users\":[]}");

        // 创建系统日志
        SystemLog systemLog = new SystemLog();
        systemLog.setLevel("INFO");
        systemLog.setLoggerName("com.example.App");
        systemLog.setMessage("Application started successfully");
        systemLog.setThreadName("main");

        // 发送API日志消息
        Message<ApiLog> apiLogMessage = new Message<>(ApiLogListener.LOG_TYPE, apiLog);
        kafkaProducerService.sendMessage(apiLogMessage);
        System.out.println("API log message sent to T-log topic");

        // 发送系统日志消息
        Message<SystemLog> systemLogMessage = new Message<>(SystemLogListener.LOG_TYPE, systemLog);
        kafkaProducerService.sendMessage(systemLogMessage);
        System.out.println("System log message sent to T-log topic");

        // 发送未知类型日志消息
        Message<String> unknownLogMessage = new Message<>("UNKNOWN_TYPE", "This is an unknown log type");
        kafkaProducerService.sendMessage(unknownLogMessage);
        System.out.println("Unknown log message sent to T-log topic");
    }
}
