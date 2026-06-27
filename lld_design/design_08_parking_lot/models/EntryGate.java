package lld_design.design_08_parking_lot.models;

import lld_design.design_08_parking_lot.enums.GateType;
import lld_design.design_08_parking_lot.service.ParkingLot;

import java.time.LocalDateTime;

public class EntryGate extends Gate{

    public EntryGate(String id) {
        super(id);
    }

    @Override
    public GateType getType() {
        return GateType.ENTRY;
    }

    public Ticket parkVehicle(Vehicle vehicle, LocalDateTime entryTime){


        return null;

    }
}
