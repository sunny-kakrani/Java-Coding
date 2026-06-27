package solid_principles.C_liskov_substitution_principle;

public class Car implements EngineVehicle{


    @Override
    public int getNoOfWheels() {
        return 4;
    }

    @Override
    public void turnOnEngine() {
        System.out.println("Car Engine started");
    }
}
