package core_java.exceptions.generic_exceptions;

public class MyException extends RuntimeException{


    public <T> MyException(T value){

        super("Exception related to value: "+value.toString() + " of type: " +value.getClass().getName());
    }
}
