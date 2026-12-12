package com.aryak.myservice;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MyServiceApplication {
    
    private static final Logger log = LoggerFactory.getLogger(MyServiceApplication.class);

    static void main(String[] args) {
        SpringApplication.run(MyServiceApplication.class, args);
        MDC.put("requestId", "r-42");
        log.trace("trace");
        log.debug("debug");
        log.info("info");
        log.warn("warn");
        log.error("error", new RuntimeException("boom"));
    }

}
