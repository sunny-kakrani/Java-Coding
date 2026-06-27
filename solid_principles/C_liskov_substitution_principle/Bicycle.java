package solid_principles.C_liskov_substitution_principle;

public class Bicycle implements Vehicle {


    @Override
    public int getNoOfWheels() {
        return 2;
    }

}
