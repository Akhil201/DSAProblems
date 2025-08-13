package com.dsa.intermediate;

import java.util.LinkedList;
import java.util.Queue;

public class MovingAverage {

    int size;
    Queue<Integer> items = new LinkedList<>();
    public MovingAverage(int size) {
        this.size = size;
    }

    public double next(int val) {
        items.offer(val);
        if(items.size() > size) {
            items.poll();
        }
         return items.stream().mapToInt(Integer::intValue)
                .average()
                .orElse(0.0);
    }

}
