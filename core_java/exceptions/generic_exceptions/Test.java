package core_java.exceptions.generic_exceptions;

public class Test {

    public static void main(String[] args) {


        try {

            throw new MyException(123);
        } catch (MyException e) {

            System.out.println("Caught Exception: " + e.getMessage());

        }

        try {
            throw new MyException("sunny");

        } catch (MyException e) {
            System.out.println("Caught Exception: " + e.getMessage());

        }


    }
}
