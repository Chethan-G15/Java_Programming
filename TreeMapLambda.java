package com.pattern.java8fetures;

import java.util.Map;
import java.util.TreeMap;

public class TreeMapLambda {
    public static void main(String[] args){
        Map<Integer,String> map1 = new TreeMap<>();
        map1.put(2,"B");
        map1.put(3,"C");
        map1.put(4,"D");
        map1.put(1,"A");
        map1.put(26,"Z");
        System.out.println(map1);
        Map<Integer,String> map2 = new TreeMap<>((a,b)->b-a);
        map2.put(2,"B");
        map2.put(7,"C");
        map2.put(5,"D");
        map2.put(1,"A");
        map2.put(26,"Z");
        System.out.println(map2);

    }
}
