package lld_design.parking_lot;

import java.util.ArrayList;
import java.util.List;

public class Floor {

    int floorNumber;
    List<ParkingSpot> parkingSpots;

    public Floor(int floorNumber){

        this.floorNumber=floorNumber;
        parkingSpots= new ArrayList<>();
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public List<ParkingSpot> getParkingSpots() {
        return parkingSpots;
    }

    public void setFloorNumber(int floorNumber) {
        this.floorNumber = floorNumber;
    }

    public void setParkingSpots(List<ParkingSpot> parkingSpots) {
        this.parkingSpots = parkingSpots;
    }

    public ParkingSpot getAvailableParkingSpot(Vehicle vehicle){

        System.out.println("Vehicle is "+vehicle.vehicleType);

        for(ParkingSpot parkingSpot:parkingSpots){

            System.out.println("Parking Spot Occupied "+parkingSpot.isOccupied+ "&& its type is "+parkingSpot.spotType);

            if(parkingSpot.spotType.name().equalsIgnoreCase(vehicle.vehicleType.name()) && !parkingSpot.isOccupied){

                return parkingSpot;

            }
        }
        return null;
    }

    public void addSpot(ParkingSpot parkingSpot){

        parkingSpots.add(parkingSpot);
    }

    public ParkingSpot parkVehicle(Vehicle vehicle){

        ParkingSpot availableParkingSpot = getAvailableParkingSpot(vehicle);
        availableParkingSpot.assignVehice(vehicle);
        return availableParkingSpot;
    }
}
