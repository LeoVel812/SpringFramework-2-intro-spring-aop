package com.lv.aop.business;

import com.lv.aop.annotation.TrackTime;
import com.lv.aop.data.DataService2;
import org.springframework.stereotype.Service;

import java.util.Arrays;

@Service
public class BusinessService2 {

    private final DataService2 dataService2;

    public BusinessService2(DataService2 dataService2) {
        this.dataService2 = dataService2;
    }

    @TrackTime
    public int calculateMax() {
        int[] data = dataService2.retrieveData();
//        throw new RuntimeException("Something went wrong!");
        return Arrays.stream(data).max().orElse(0);
    }

}
