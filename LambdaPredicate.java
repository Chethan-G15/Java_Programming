package com.pattern.java8fetures;

import java.util.function.Predicate;

public class LambdaPredicate {
    public static void main(String[] args){
//        check the condition
        Predicate<Integer> predicate = x -> x>10000;
        System.out.println(predicate.test(1000));
//        check weather character start with C
        Predicate<String> startWithC = x-> x.toUpperCase().charAt(0) == 'C';
        System.out.println(startWithC.test("Chethu"));
//        check weather character end with n
        Predicate<String> endWithN = x-> x.toUpperCase().charAt(x.length()-1) =='N';
        System.out.println(endWithN.test("chethan"));
//        check and in predicate
        Predicate<String> startWitCandEndWithN =startWithC.and(endWithN);
        System.out.println(startWitCandEndWithN.test("chethan"));
//        check with or in predicate
        Predicate<String> or = startWithC.or(endWithN);
        System.out.println(or.test("Choos"));
//        check for negate
        System.out.println(startWithC.negate().test("chetu"));
//        check for equal
        Predicate<String> equal = Predicate.isEqual("chetu");
        System.out.println(equal.test("chet"));

    }
}
