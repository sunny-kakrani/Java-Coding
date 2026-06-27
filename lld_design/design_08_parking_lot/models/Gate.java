package lld_design.design_08_parking_lot.models;

import lld_design.design_08_parking_lot.enums.GateType;

public abstract class Gate {

    private String id;

    public Gate(String id){
        this.id=id;
    }

    public abstract GateType getType();
}
