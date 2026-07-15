package com.pattern.patternlist;

public class ValueControlling {
    public static void main(String[] args){
        int val=1;
        for(int index=0; index<=5; index++){
            for(int j=0; j<=5; j++){
                System.out.print(val+" ");
                val+=1;
            }
            System.out.println(" ");
            if(val>5){
                val=1;
            }
        }
    }
}
