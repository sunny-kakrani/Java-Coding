package lld_design.design_08_parking_lot.models;

import lld_design.design_08_parking_lot.enums.GateType;
import lld_design.design_08_parking_lot.enums.PaymentMode;

import java.time.LocalDateTime;

public class ExitGate extends Gate{


    public ExitGate(String id) {
        super(id);
    }

    @Override
    public GateType getType() {
        return GateType.EXIT;
    }

    public void unparkVehicle(String ticketId, LocalDateTime exitTime , PaymentMode paymentMode){
        
    }
}
