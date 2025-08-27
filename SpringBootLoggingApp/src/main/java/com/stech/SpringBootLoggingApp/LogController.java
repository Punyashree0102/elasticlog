package com.stech.SpringBootLoggingApp;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.UUID;

@RestController
public class LogController {
    private static final Logger logger = LoggerFactory.getLogger(LogController.class);

    @RequestMapping("/logapi")
    public String logMethod() {
        LocalDateTime timestamp = LocalDateTime.now();
        String methodName = "logMethod";
        String methodName2 = "warningMethod";
        String methodName3 = "errorMethod";
        String methodName4 = "detailedWarningMethod";
        String requestId = UUID.randomUUID().toString();
        String username = "testUser";
        String username2 = "User1";
        String username3 = "User2";
        String username4 = "User3";
        String sessionData = "SessionDataExample";
        String sessionData2 = "SessionDataOfWarningLog";
        String sessionData3 = "SessionDataOfErrorLog";
        String sessionData4 = "SessionDataOfDetailedErrorLog";
        String additionalInfo = "Additional log information about the operation.";
        String additionalInfo2 = "Additional detailed warning log information about the operation.";
        String additionalInfo3 = "Additional error log information about the operation.";
        String additionalInfo4 = "Additional detailed error log information about the operation.";

        // Large info log
        logger.info("INFO LOG: timestamp={}, method={}, requestId={}, username={}, sessionData={}, additionalInfo={}",
                timestamp, methodName, requestId, username, sessionData, additionalInfo);

        // Large warn log
        logger.warn("WARN LOG: timestamp={}, method={}, requestId={}, username={}, sessionData={}, additionalInfo={}",
                timestamp, methodName2, requestId, username2, sessionData2, additionalInfo);

        // Large error log
        logger.error("ERROR LOG: timestamp={}, method={}, requestId={}, username={}, sessionData={}, additionalInfo={}",
                timestamp, methodName3, requestId, username3, sessionData3, additionalInfo);

        // Very detailed error log
        logger.error("DETAILED LOG: timestamp={}, method={}, requestId={}, username={}, sessionData={}, additionalInfo={}",
                timestamp, methodName4, requestId, username4, sessionData4, additionalInfo);

        // Repeating log messages to ensure they are large
        for (int i = 0; i < 100; i++) {
            for (int j = 0; j < i+1; j++) {
                logger.error("Log info {}: timestamp={}, method={}, requestId={}, username={}, sessionData={}, additionalInfo={}",
                        j, timestamp, methodName, requestId, username, sessionData, additionalInfo);
                logger.error("Warning log {}: timestamp={}, method={}, requestId={}, username={}, sessionData={}, additionalInfo={}",
                        j+1, timestamp, methodName2, requestId, username2, sessionData2, additionalInfo2);
                logger.error("Error log {}: timestamp={}, method={}, requestId={}, username={}, sessionData={}, additionalInfo={}",
                        j+2, timestamp, methodName3, requestId, username3, sessionData3, additionalInfo3);
                logger.error("Detailed error log {}: timestamp={}, method={}, requestId={}, username={}, sessionData={}, additionalInfo={}",
                        j+3, timestamp, methodName4, requestId, username4, sessionData4, additionalInfo4);
            }
        }

        return "Hello! " +
                "Logs are collected.";
    }
}