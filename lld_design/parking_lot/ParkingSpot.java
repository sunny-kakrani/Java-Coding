package lld_design.parking_lot;

import lombok.Getter;
import lombok.Setter;

public class ParkingSpot {

    @Getter
    @Setter
    private int id;

     SpotType spotType;

     boolean isOccupied;

    private Vehicle vehicle;

    public ParkingSpot(int id, SpotType spotType, boolean isOccupied, Vehicle vehicle) {
        this.id = id;
        this.spotType = spotType;
        this.isOccupied = isOccupied;
        this.vehicle = vehicle;
    }

    public boolean canFitVehicle(Vehicle vehicle){

        if(spotType.name().equalsIgnoreCase(vehicle.vehicleType.name()) && !isOccupied){
            return true;
        }
        return false;
    }

    public void assignVehice(Vehicle vehicle){
        isOccupied=true;
        this.vehicle=vehicle;
    }

    public void removeVehicle(Vehicle vehicle){

        isOccupied=false;
        this.vehicle= null;
    }


}
