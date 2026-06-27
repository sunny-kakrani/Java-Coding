package solid_principles.C_liskov_substitution_principle;

public class Bike implements  EngineVehicle{
    @Override
    public int getNoOfWheels() {
        return 2;
    }

    @Override
    public void turnOnEngine() {
        System.out.println("Bike Engine Started");
    }
}
