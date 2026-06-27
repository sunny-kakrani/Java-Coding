package core_java.collection.D_comparable;

import java.util.ArrayList;
import java.util.List;

public class EmployeeUtil {

    public static List<Employee> getEmployeeList(){

        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(7691,"David",5000, 30));
        employees.add(new Employee(7278,"Craig",4000,10));
        employees.add(new Employee(7834, "Turner",6000,20));
        employees.add(new Employee(7788,"Scott", 5000, 30));
        employees.add(new Employee(7027,"Wilson",3000,10));
        employees.add(new Employee(7625,"Allen",9000,20));
        employees.add(new Employee(7201,"Patrick", 7000,7));

        return employees;

    }
}
