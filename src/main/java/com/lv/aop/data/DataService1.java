package com.lv.aop.data;

import org.springframework.stereotype.Repository;

@Repository
public class DataService1 {
    public int[] retrieveData() {
        return new int[]{1342, 3124, 53, 12, 54};
    }
}
