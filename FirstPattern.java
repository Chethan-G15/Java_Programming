package com.pattern.patternlist;

public class FirstPattern {
    public static void main(String[] args){
        VerticalStarPattern vsp =new VerticalStarPattern();
        vsp.printPattern();
    }
}
class VerticalStarPattern{
    void printPattern(){
        System.out.println("*");
        System.out.println("*");
        System.out.println("*");
    }
}



