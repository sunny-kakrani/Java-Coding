package core_java.collection.H_streams.streams_02;

import java.util.*;
import java.util.stream.Collectors;

public class Test {

    public static void main(String[] args) {

        List<Employee> employees = EmployeeUtils.getEmployees();

        // 1. Printing the Employees

        /*System.out.println("Printing the employees with name & salary");
         employees.stream().
                 forEach(e-> System.out.println(e.getName()+":"+e.getSalary()));

        System.out.println("Printing the employees");

        employees.stream().
                forEach(System.out::println);

        System.out.println();*/

        // 2. Filter Operation and collect Operation

        /*List<Employee> developmentEmployees = employees.stream().
                filter(e -> e.getDept().equals("Development") && e.getSalary() > 80000).
                collect(Collectors.toList());

        System.out.println(developmentEmployees);

        System.out.println();

        Map<Integer, String> developmentEmployeesMap = employees.stream().
                filter(e -> e.getDept().equals("Development") && e.getSalary() > 80000).
                collect(Collectors.toMap(Employee::getId, Employee::getName));

        System.out.println(developmentEmployeesMap);

        System.out.println();  */

        // 3. map and distinct

        /*List<String> depts= employees.stream().
                map(e -> e.getDept()).
                distinct().
                collect(Collectors.toList());
        System.out.println(depts);

        System.out.println();*/


        //4. flatMap usage


        /*List<String> projectNames = employees.stream().
                flatMap(e -> e.getProjects().stream()).
                map(project -> project.getName()).
                distinct().
                collect(Collectors.toList());

        System.out.println(projectNames);

        System.out.println();*/

        // 5. Sorting of Employees

        /*System.out.println("Ascending Order Sorting:");
        employees.stream().
                sorted(Comparator.comparing(emp->emp.getSalary())).
                forEach(System.out::println);

        System.out.println();

        System.out.println("Descending Order Sorting");
        employees.stream().
                sorted(Comparator.comparing(Employee::getSalary).reversed()).
                forEach(System.out::println);

        System.out.println();*/

        // 5. min & max functionality : Instead of using this , Use SORTING logic

        /*System.out.println("Highest Paid Employee");

        Optional<Employee> highestPaidEmployee   = employees.stream().
                sorted(Comparator.comparing(Employee::getSalary).reversed()).findFirst();
        System.out.println(highestPaidEmployee.get());

        System.out.println("Lowest Paid Employee");

        Optional<Employee> lowestPaidEmployee = employees.stream().
                sorted(Comparator.comparing(Employee::getSalary)).
                findFirst();

        System.out.println(lowestPaidEmployee);*/


        //6. Grouping logic :

       /*Map<String,List<Employee> >genderEmployeeMap=employees.stream().
               collect(Collectors.groupingBy(Employee::getGender));
        System.out.println(genderEmployeeMap);

        System.out.println();

        //Gender -> Counting

        Map<String, Long> genderCountMap = employees.stream().
                collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()));
        System.out.println(genderCountMap);

        //Gender -> [List of names]

        //Approach 1 (very basic)  -> Not recommended for Streams

        Map<String,List<Employee>>map=employees.stream().
                collect(Collectors.groupingBy(Employee::getGender));

        Map<String,List<String>> genderEmployeeGroupingApproach1= new HashMap<>();

        map.entrySet().forEach(entry->{

            String gender=entry.getKey();
            List<String> employeesNames=entry.getValue().stream().map(emp->emp.getName()).collect(Collectors.toList());
            genderEmployeeGroupingApproach1.put(gender,employeesNames);
        });

        System.out.println(genderEmployeeGroupingApproach1);

        // Approach 2 : Little lengthy

        Map<String, List<String>> genderEmployeeGroupingApproach2 = employees.stream().
                collect(Collectors.groupingBy(Employee::getGender)).
                entrySet().
                stream().
                collect(Collectors.toMap(entry -> entry.getKey(), entry -> {
                    List<String> names = entry.getValue().stream().map(e -> e.getName()).collect(Collectors.toList());
                    return names;
                }));

        System.out.println(genderEmployeeGroupingApproach2);


        //Approach 3 : Using Collectors.collectingAndThen()


        Map<String, List<String>> employeeGroupingByNames3 = employees.stream().
                collect(Collectors.groupingBy(Employee::getGender,
                        Collectors.collectingAndThen(Collectors.toList(), list -> list.stream().map(e -> e.getName()).
                                collect(Collectors.toList()))));

        System.out.println(employeeGroupingByNames3);
*/
        //7. findFirst()

        /*Optional<Employee> findFirstElement = employees.stream().
                filter(e -> e.getDept().equals("Development")).
                findFirst();
        //System.out.println(findFirstElement.get());   //Chance of getting the NPE

        if(findFirstElement.isPresent()){
            System.out.println(findFirstElement.get());
        }

        System.out.println();
        Employee firstEmployee = employees.stream().
                filter(e -> e.getDept().equals("Development1")).
                findFirst().
                orElse(new Employee());

        System.out.println(firstEmployee);

        System.out.println();

        Employee employee = employees.stream().
                filter(e -> e.getDept().equals("Development")).
                findFirst().
                orElseThrow(() -> new IllegalArgumentException("Employee not found"));
        System.out.println(employee);

        //8. findAny()

        Employee findAnyEmployee = employees.stream().
                filter(e -> e.getDept().equals("Development")).
                findAny().orElseThrow(() -> new IllegalArgumentException("Employee not found"));
        System.out.println(findAnyEmployee);

        //anyMatch(Predicate) , allMatch(Predicate) , noneMatch(Predicate)

        boolean developmentEmployeeAnyMatch = employees.stream().
                anyMatch(e -> e.getDept().equals("Development"));
        System.out.println("Is there any employee match from development Department: "+developmentEmployeeAnyMatch);


        boolean developmentEmployeeAllMatch = employees.stream().
                allMatch(e -> e.getDept().equals("Development"));
        System.out.println(developmentEmployeeAllMatch);

        boolean isNoneMatch = employees.stream().
                noneMatch(e -> e.getDept().equals("HR"));
        System.out.println(isNoneMatch);

        System.out.println();*/

        //9 . limit

       List<Employee> topPaidEmployees = employees.stream().
               sorted(Comparator.comparing(Employee::getSalary).reversed()).
               limit(3).
               collect(Collectors.toList());

        topPaidEmployees.forEach(e-> System.out.println(e.getName()));

        System.out.println();

        // 10. Skip Operation

       List<Employee> skippedEmployees = employees.stream().
               skip(3).
               collect(Collectors.toList());
        System.out.println(skippedEmployees);

    }
}
