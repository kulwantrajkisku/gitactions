package com.programming;

import org.springframework.stereotype.Component;

@Component
public class CalculatorService {
    public int add(int x, int y){
        return x + y;
    }
}
