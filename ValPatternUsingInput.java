package com.pattern.patternlist;

import java.util.Scanner;

public class ValPatternUsingInput {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter row value");
        int rows = sc.nextInt();
        System.out.println("Enter row value");
        int cols = sc.nextInt();
        int val = rows;
        for(int row=1;row<=rows;row++){
            for(int col=1;col<=cols;col++){
                System.out.print(val+ " ");
                val-=1;
            }
            System.out.println(" ");
            if(val<1){
                val=rows;
            }
        }
    }
}
