package repository;

import domain.ParkingSlot;
import domain.Ticket;
import domain.Vehicle;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class SlotRepository {
    Map<UUID,ParkingSlot> slots=new ConcurrentHashMap<>();
    Map<UUID,Vehicle> slotToVehicleMapping=new ConcurrentHashMap<>();

    public void addSlots(ParkingSlot parkingSlot) {
//        System.out.println("Ravi nandan mishra "+slots.size());
//        System.out.println("while adding slot the slotId is "+parkingSlot.getParkingSlotId());
        slots.put(parkingSlot.getParkingSlotId(),parkingSlot);
    }

    public ParkingSlot isSlotAvailable(Vehicle.VehicleType vehicleType) {
        System.out.println("Slots size is "+slots.size());
        for (ParkingSlot slot : slots.values()) {
            if(slot.getVehicleType() == vehicleType && !slot.getOccupiedStatus()){
                System.out.println("The slot which is available is "+slot.getParkingSlotId());
                return slot;
            }
        }
        return null;
    }

    public void assignSlotToVehicle(Vehicle vehicle, ParkingSlot slot) {
        slotToVehicleMapping.put(slot.getParkingSlotId(),vehicle);
        System.out.println("Previous occupied status for slot "+slot.getParkingSlotId()+" is "+slot.getOccupiedStatus());
        slot.updateOccupiedStatus();
        System.out.println("Slot is assigned and current occupied status is "+slot.getOccupiedStatus());
    }

    public void releaseSlot(UUID slotId) {
        System.out.println("while releasing slot the slotId is "+slotId);
        slotToVehicleMapping.remove(slotId);
        slots.get(slotId).updateOccupiedStatus();
        System.out.println("Slot released for slotId "+slotId);
    }
}
