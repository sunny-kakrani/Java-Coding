package core_java.enums.enum_02_enum_with_constructor;

public class Test {

    public static void main(String[] args) {

        Day dayOfWeek = Day.getEnumFromValue(103);
        System.out.println(dayOfWeek.getComment());


    }
}
