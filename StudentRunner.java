package com.pattern.java8fetures.sortcustometype;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class StudentRunner {
    public static void main(String[] args){
        Student s1 = new Student(1,"Abhi");
        Student s2 = new Student(2,"Shivu");
        Student s3 = new Student(3,"Ganesh");
        List<Student>list = new ArrayList<>();
        list.add(s1);
        list.add(s2);
        list.add(s3);
//        the below will not work because it will Custome type will not sort automatically it need comparator
//        Collections.sort(list);
        Collections.sort(list,(a,b)->b.id- a.id);
        System.out.println(list);
    }
}
