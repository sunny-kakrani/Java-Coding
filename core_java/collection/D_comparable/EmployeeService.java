package core_java.collection.D_comparable;

import java.util.List;
import java.util.stream.Collectors;

public class EmployeeService {

    public List<Employee> sortEmployeesById(){

        List<Employee> employees = EmployeeUtil.getEmployeeList();

        List<Employee> sortEmployeesbyId = employees.stream().sorted().collect(Collectors.toList());

        return sortEmployeesbyId;

    }

    public static void main(String[] args) {

        EmployeeService employeeService = new EmployeeService();
        List<Employee> sortedList=employeeService.sortEmployeesById();
        sortedList.forEach(System.out::println);


    }
}
