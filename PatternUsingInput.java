package com.pattern.patternlist;

import com.sun.xml.internal.ws.api.client.SelectOptimalEncodingFeature;
import sun.awt.geom.AreaOp;

import java.util.Scanner;

public class PatternUsingInput {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the row value");
        int rows = sc.nextInt();
        System.out.println("Enter the row value");
        int cols = sc.nextInt();
        for(int row=1;row<=rows;row++){
            for(int col=1;col<=cols;col++){
                System.out.print("*"+" ");
            }
            System.out.println(" ");
        }

    }
}
