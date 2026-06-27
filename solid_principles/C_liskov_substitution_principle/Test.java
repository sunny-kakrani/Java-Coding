package solid_principles.C_liskov_substitution_principle;

import java.util.ArrayList;
import java.util.List;

public class Test {

    public static void main(String[] args) {

        List<EngineVehicle> vehicleList = new ArrayList<>();

        vehicleList.add(new Car());
        vehicleList.add(new Bike());

        for(EngineVehicle vehicle : vehicleList){
            vehicle.turnOnEngine();
        }

    }
}
