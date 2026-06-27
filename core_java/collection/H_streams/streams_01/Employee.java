package core_java.collection.H_streams.streams_01;

import java.util.ArrayList;
import java.util.List;

public class Employee {

    private int id ;

    private String name;

     private double  salary;

    private String designation;

    private List<String> emails = new ArrayList<>();

    public Employee(int id , String name , double salary , String designation , String email1 , String email2){

        this.id=id;
        this.name=name;
        this.salary=salary;
        this.designation = designation;
        emails.add(email1);
        emails.add(email2);
    }


    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public String getDesignation() {
        return designation;
    }

    public List<String> getEmails() {
        return emails;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                ", designation='" + designation + '\'' +
                ", emails=" + emails +
                '}';
    }

    @Override
    public int hashCode(){
        return name.hashCode();
    }

    public boolean equals(Object o){

        if(this==o)
            return true;

        if(o instanceof Employee){
            Employee employee=(Employee)o;
            if(this.name.equals(employee.name))
                return true;
            return false;
        }

        return false;
    }

}
