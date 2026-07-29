package com.pattern.java8fetures;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class LambdaFunction {
    public static void main(String[] args){
//        Function which will return length
        Function<String,Integer> len = x -> x.length();
        System.out.println(len.apply("Chethan"));
//        Function that return three Char
        Function<String,String> subString = x->x.substring(0,4);
        System.out.println(subString.apply("Chethan"));
//        Function to conver to upper
        Function<String,String> toupper = x-> x.toUpperCase();
        System.out.println(toupper.apply("abc"));
//        Function to return the substring witch coverting to uppercase and return len
        Function<String, List<Object>> allinone = x->{
            List<Object> l1 = new ArrayList<>();
           String result =x.substring(0,3).toUpperCase();
           l1.add(result);
           int result1=result.length();
           l1.add(result1);
           return l1;
        };
        System.out.println(allinone.apply("chethan"));

    }
}
