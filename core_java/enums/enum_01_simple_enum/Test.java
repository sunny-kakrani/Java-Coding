package core_java.enums.enum_01_simple_enum;

public class Test {


    public static void main(String[] args) {

        Beer kingFisher = Beer.KF;
        System.out.println(kingFisher);

        Beer[] beerBrands = Beer.values();

        for (Beer beer : beerBrands) {

            System.out.println(beer + " -> " + beer.ordinal());
        }

    }
}
