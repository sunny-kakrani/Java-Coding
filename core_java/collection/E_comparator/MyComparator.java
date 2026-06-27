package core_java.collection.E_comparator;

import java.util.Comparator;

public class MyComparator implements Comparator<Employee> {


    @Override
    public int compare(Employee obj1, Employee obj2) {

        if(obj1.getSalary()<obj2.getSalary()){
            return -1;
        }
        else if(obj2.getSalary()>obj2.getSalary()){
            return +1;
        }
        else {
            return 0;
        }
    }
}
