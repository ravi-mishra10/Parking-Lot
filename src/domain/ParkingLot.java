package domain;

import java.util.List;
import java.util.UUID;

public class ParkingLot {
    private List<UUID> parkingLot;

    public ParkingLot(List<UUID> floors){
        if(floors!=null){
            parkingLot=floors;
        }
    }
}
