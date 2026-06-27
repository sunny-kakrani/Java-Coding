package core_java.collection.E_comparator;

public class Employee {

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

}
