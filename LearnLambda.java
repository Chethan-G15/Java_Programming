package com.pattern.java8fetures;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LearnLambda {
    public static void main(String[] args){
//        Message msg = (name)->{
//            System.out.println("Hello "+name);
//        };
//        msg.print("chethan");

//        Message len = name -> name.length();
//        System.out.println(len.print("ABC"));

//        Message msg = name ->{
//           String[] chars = name.split("");
//           for(String ch:chars){
//               System.out.println(ch);
//           }
//        };
//        msg.print("CHETHAN");


        List<Integer> list = new ArrayList<>();
        list.add(2);
        list.add(8);
        list.add(3);
        list.add(10);
        list.add(6);
        list.add(1);
//        MyClass myclass = new MyClass();
        System.out.println(list);
        Collections.sort(list);
        System.out.println(list);
        Collections.sort(list,(a,b)->b-a);
        System.out.println(list);


    }
}
