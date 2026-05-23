package domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class Floor {
    private UUID floorId;
    private int level;
    private List<ParkingSlot> slots;

    public Floor(int level){
        this.floorId =UUID.randomUUID();
        this.level=level;
        this.slots=new ArrayList<>();
    }

    public UUID getFloorId() {
        return floorId;
    }

    public List<ParkingSlot> getSlots() {
        return slots;
    }

    public void setSlots(List<ParkingSlot> parkingSlotList) {
        slots=parkingSlotList;
    }
}
