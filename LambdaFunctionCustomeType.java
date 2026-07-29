package com.pattern.java8fetures.sortcustometype;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;

public class LambdaFunctionCustomeType {
    public static void main(String[] args){
       Stud s1 =new Stud(1,"Abhi");
       Stud s2 =new Stud(2,"Bhargav");
       Stud s3 =new Stud(3,"Chiru");
       List<Stud> students =new ArrayList<>();
       students.add(s1);
       students.add(s2);
       students.add(s3);

       Function<List<Stud>,List<Object>> subStringWithCapitalWitLen = l1->{
           List<Object> dum= new ArrayList<>();
           for(Stud s:students){
               String res=s.getName().substring(0,3).toUpperCase();
               int res1 = res.length();
               dum.add(res);
               dum.add(res1);
           }
           return dum;
       };
       System.out.println(subStringWithCapitalWitLen.apply(students));
    }
}

class Stud{
    private int id;
    private String name;
    Stud(int id,String name){
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}