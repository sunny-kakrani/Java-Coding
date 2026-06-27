package core_java.collection.D_comparable;

public class Employee implements Comparable<Employee> {


    private int empno;
    private String ename;
    private double salary;
    private int depno;

    public Employee(int empno, String ename, double salary, int depno) {
        this.empno = empno;
        this.ename = ename;
        this.salary = salary;
        this.depno = depno;
    }

    public int getEmpno() {
        return empno;
    }

    public String getEname() {
        return ename;
    }


    public double getSalary() {
        return salary;
    }

    public int getDepno() {
        return depno;
    }
    @Override
    public String toString() {
        return "Employee{" +
                "empno=" + empno +
                ", ename='" + ename + '\'' +
                ", salary=" + salary +
                ", depno=" + depno +
                '}';
    }


    @Override
    public int compareTo(Employee obj) {
        return this.empno-obj.empno;
    }
}
