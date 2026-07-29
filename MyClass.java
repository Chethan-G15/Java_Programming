package com.pattern.java8fetures;

import java.util.Comparator;

public class MyClass implements Comparator<Integer> {
    public int compare(Integer a, Integer b){
        return b-a;
    }
}
