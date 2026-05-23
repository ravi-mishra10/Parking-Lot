package domain;

import java.util.UUID;

public class ParkingSlot {
    //Used vehicleId because i think that a vehicle will be parked afterward but we need to
    //just think about the properties related to a parking slot, what will happen before or
    //after that should not change the properties of current class
    private UUID parkingSlotId;
//    public UUID vehicleId;
    private int floorNumber;
    private Vehicle.VehicleType parkingSlotType;
    private boolean isOccupied;


    public UUID getParkingSlotId() {
        return parkingSlotId;
    }

    public Vehicle.VehicleType getVehicleType() {
        return parkingSlotType;
    }


    public ParkingSlot(int floorNumber, Vehicle.VehicleType parkingSlotType, boolean isOccupied){
        this.parkingSlotId=UUID.randomUUID();
        this.floorNumber=floorNumber;
        this.parkingSlotType=parkingSlotType;
        this.isOccupied=isOccupied;
    }

    public boolean getOccupiedStatus() {
        return isOccupied;
    }

    public void updateOccupiedStatus() {
        this.isOccupied=!isOccupied;
    }
}
