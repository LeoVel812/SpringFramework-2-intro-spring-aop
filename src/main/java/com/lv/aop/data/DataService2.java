package com.lv.aop.data;

import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

@Repository
public class DataService2 {
    private static final org.slf4j.Logger log = LoggerFactory.getLogger(DataService2.class);

    public int[] retrieveData() {
        try {
            Thread.sleep(15);
        } catch (InterruptedException e) {
            log.info("exception thrown when sleeping: {}", e.getMessage());
            Thread.currentThread().interrupt();
        }
        return new int[]{1444342, 3124, 535, 12, 5, 4, 2, -234};
    }
}
