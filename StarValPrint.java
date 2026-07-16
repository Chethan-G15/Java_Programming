package com.pattern.patternlist;

import java.util.Scanner;

public class StarValPrint {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the row value");
        int rows = sc.nextInt();
        System.out.println("Enter the col value");
        int cols = sc.nextInt();
        int val=1;
        for(int row=1;row<=rows;row++){
            for(int col=1;col<=cols;col++){
                System.out.print(" "+"*"+" "+val);
            }
            System.out.println(" ");
        }

    }
}
