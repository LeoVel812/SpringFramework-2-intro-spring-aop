package com.lv.aop.data;

import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

@Repository
public class DataService1 {
    private static final org.slf4j.Logger log = LoggerFactory.getLogger(DataService1.class);

    public int[] retrieveData() {
        try {
            Thread.sleep(15);
        } catch (InterruptedException e) {
            log.info("exception thrown when sleeping: {}", e.getMessage());
            Thread.currentThread().interrupt();
        }
        return new int[]{1342, 3124, 53, 12, 54};
    }
}
