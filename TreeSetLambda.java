package com.pattern.java8fetures;

import java.util.Set;
import java.util.TreeSet;

public class TreeSetLambda {
    public static void main(String[] args){
        Set<Integer> s1 = new TreeSet<>((a,b)->b-a);
        s1.add(10);
        s1.add(20);
        s1.add(3);
        s1.add(23);
        s1.add(16);
        System.out.println(s1);
        Set<Integer> s2 = new TreeSet<>();
        s2.add(15);
        s2.add(14);
        s2.add(11);
        s2.add(10);
        s2.add(9);
        System.out.println(s2);
    }
}
