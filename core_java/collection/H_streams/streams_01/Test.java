package core_java.collection.H_streams.streams_01;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Test {


    public static void main(String[] args) {


        List<Employee> empList = EmployeeUtils.getEmployees();


        // 1. filtering the employee objects based on sde1 designation

        empList.stream().
                filter(obj -> obj.getDesignation().equals("sde1")).
                forEach(System.out::println);

        System.out.println();

        // 2. remove those employees which have same name

        empList.stream().
                filter(obj -> obj.getDesignation().equals("sde1")).
                distinct().
                forEach(System.out::println);

        System.out.println();

        // 3. sort those employees based on decreasing salary

        empList.stream().
                filter(obj -> obj.getDesignation().equals("sde1")).
                distinct().
                sorted(Comparator.comparing(Employee::getSalary).reversed()).
                forEach(System.out::println);

        System.out.println();

        // 4. now return employees with double their salary + You can collect in the list as well using (Collectors.toList() method)

        empList.stream().
                filter(obj -> obj.getDesignation().equals("sde1")).
                distinct().
                sorted(Comparator.comparing(Employee::getSalary).reversed()).
                map(emp -> new Employee(emp.getId(), emp.getName(), emp.getSalary() * 2, emp.getDesignation(), emp.getEmails().get(0), emp.getEmails().get(1))).
                forEach(System.out::println);


        System.out.println();

        // 5. For all those employees for which we have doubled the salary , find its salary sum and assign to employee called "Suman" :

      Double salarySum= empList.stream().
                filter(obj -> obj.getDesignation().equals("sde1")).
                distinct().
                map(emp -> emp.getSalary() * 2).
               reduce(0.0,(a,b)->a+b);

        Employee suman = new Employee(1000, "Suman", salarySum, "Executive Director", "suman1@gmail.com", "suman2@gmail.com");
        System.out.println(suman);

        System.out.println();

        // 6. Usage of flatMap : For the above employees , find out their emails.

        List<String> emails = empList.stream().
                filter(obj -> obj.getDesignation().equals("sde1")).
                distinct().
                sorted(Comparator.comparing(Employee::getSalary).reversed()).
                flatMap(emp -> emp.getEmails().stream()).collect(Collectors.toList());

        System.out.println(emails);

    }


}
