package core_java.collection.H_streams.streams_01;

import java.util.ArrayList;
import java.util.List;

public class EmployeeUtils {


    public static List<Employee> getEmployees(){

        List<Employee> empList = new ArrayList<>();

        empList.add(new Employee(1,"aman",70000,"sde1","aman1@gmail.com","aman2@gmail.com"));
        empList.add(new Employee(2,"amit",80000,"lead","amit1@gmail.com","amit2@gmail.com"));
        empList.add(new Employee(3,"varun",90000,"sde1","varun1@gmail.com","varun2@gmail.com"));
        empList.add(new Employee(4,"rahul",70000,"sde2","rahul1@gmail.com","rahul2@gmail.com"));
        empList.add(new Employee(5,"aman",75000,"sde1","aman3@gmail.com","aman4@gmail.com"));
        empList.add(new Employee(6,"neha",85000,"sde1","neha1@gmail.com","neha2@gmail.com"));
        empList.add(new Employee(7,"rohit",60000,"tester","rohit1@gmail.com","rohit2@gmail.com"));
        empList.add(new Employee(8,"simran",95000,"sde1","simran1@gmail.com","simran2@gmail.com"));
        empList.add(new Employee(9,"varun",92000,"sde1","varun3@gmail.com","varun4@gmail.com"));
        empList.add(new Employee(10,"kiran",88000,"manager","kiran1@gmail.com","kiran2@gmail.com"));
        empList.add(new Employee(11,"pooja",77000,"sde1","pooja1@gmail.com","pooja2@gmail.com"));
        empList.add(new Employee(12,"neha",83000,"sde1","neha3@gmail.com","neha4@gmail.com"));

        return empList;

    }
}
