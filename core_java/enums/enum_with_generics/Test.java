package core_java.enums.enum_with_generics;

public class Test {


    public static void main(String[] args) {
        Operation addOperation = Operation.ADD;
        Double res1= addOperation.apply(10,20);

        System.out.println(res1);

        Operation multiplyOperation = Operation.MULTIPLY;
        double res2=multiplyOperation.apply(10,20);

        System.out.println(res2);


    }
}
