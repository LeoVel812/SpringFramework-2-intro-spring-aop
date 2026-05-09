package com.lv.aop;

import com.lv.aop.business.BusinessService1;
import com.lv.aop.business.BusinessService2;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class IntroSpringAopApplication implements CommandLineRunner {
    private static final Logger log = LoggerFactory.getLogger(IntroSpringAopApplication.class);

    private final BusinessService1 businessService1;
    private final BusinessService2 businessService2;

    public IntroSpringAopApplication(BusinessService1 businessService1, BusinessService2 businessService2) {
        this.businessService1 = businessService1;
        this.businessService2 = businessService2;
    }

    public static void main(String[] args) {
        SpringApplication.run(IntroSpringAopApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        try {
            log.info("Business Service 1 value returned: {}", businessService1.calculateMax());
            log.info("Business Service 2 value returned: {}", businessService2.calculateMax());
        } catch (Exception e) {
            log.info("An exception was thrown!, message: {}", e.getLocalizedMessage());
        }
    }
}
