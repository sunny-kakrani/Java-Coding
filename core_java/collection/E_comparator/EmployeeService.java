package core_java.collection.E_comparator;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class EmployeeService {

    public List<Employee> sortEmployeesBySalary(){

        List<Employee> employees= EmployeeUtil.getEmployeeList();

        List<Employee> employeesSortedBySalary=employees.stream().sorted(Comparator.comparing(Employee::getSalary)).collect(Collectors.toList());

        return employeesSortedBySalary;

    }

    public List<Employee> sortEmployeesByDeptNo(){
        List<Employee> employees= EmployeeUtil.getEmployeeList();

        List<Employee> employeesSortedByDeptNo=employees.stream().sorted(Comparator.comparing(Employee::getDepno).reversed()).collect(Collectors.toList());
        return employeesSortedByDeptNo;

    }

    public List<Employee> sortEmployeesByName(){

        List<Employee> employees=EmployeeUtil.getEmployeeList();

        List<Employee> employeesSortedByName= employees.stream().sorted(Comparator.comparing(Employee::getEname)).collect(Collectors.toList());
        return employeesSortedByName;
    }

    public static void main(String[] args) {

        EmployeeService employeeService = new EmployeeService();

        List<Employee> employeeList1=employeeService.sortEmployeesBySalary();
        employeeList1.forEach(System.out::println);

        System.out.println();

        List<Employee> employeeList2=employeeService.sortEmployeesByDeptNo();
        employeeList2.forEach(System.out::println);

        System.out.println();

        List<Employee> employeesList3 = employeeService.sortEmployeesByName();
        employeesList3.forEach(System.out::println);

    }
}
