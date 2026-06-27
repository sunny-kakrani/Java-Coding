package lld_design.design_01_immutability;

import java.util.ArrayList;
import java.util.List;

public final class Student {

    private final String name;
    private final int age;
    private final List<String> hobbies;

    public Student(String name , int age , List<String> hobbies){
        this.name=name;
        this.age=age;
        this.hobbies = new ArrayList<>(hobbies);  //Use Deep Copy
    }

    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }

    public List<String> getHobbies(){
        return new ArrayList<>(hobbies);      //Use Deep Copy
    }
}
