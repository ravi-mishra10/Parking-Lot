package repository;

import domain.Floor;
import domain.ParkingSlot;
import domain.Vehicle;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class FloorsRepository {
    //key is floorId and value is floor
    Map<UUID, Floor> floors=new ConcurrentHashMap<>();
    Map<Integer,UUID> floorNumToId=new ConcurrentHashMap<>();

    public void addFloors(int level){
        if(isFloorExist(level)){
            return;
        }
        for(int i=0;i<level;i++){
            Floor floor=new Floor(i);
            floorNumToId.put(i,floor.getFloorId());
            floors.put(floor.getFloorId(),floor);
            System.out.println("Empty floor number "+i+" is initialised");
        }
    }


    public boolean isFloorExist(int floorNum) {
        return floorNumToId.containsKey(floorNum);
    }

    public void addSlotsToFloor(int floorNum, List<ParkingSlot> parkingSlotList) {
        List<ParkingSlot> combinedParkingSlotList=new ArrayList<>();
        UUID floorId=floorNumToId.get(floorNum);
        Floor floor=floors.get(floorId);
        for(int i=0;i<floor.getSlots().size();i++){
            combinedParkingSlotList.add(floor.getSlots().get(i));
        }
        for (ParkingSlot parkingSlot : parkingSlotList) {
            combinedParkingSlotList.add(parkingSlot);
        }
        floor.setSlots(combinedParkingSlotList);
    }

    public void logSlotsInEachFloors(int levels) {
//        System.out.println(floors.size());
        for(int i=0;i<levels;i++){
            if(!isFloorExist(i)){
                continue;
            }
            UUID floorId=floorNumToId.get(i);
//            System.out.println(floorId);
            Floor floor=floors.get(floorId);
            int totalSlots=floor.getSlots().size();
            System.out.println("Floor Number "+i+" has "+totalSlots+" slots");
        }
    }

    public void isSlotExist(Vehicle.VehicleType vehicleType) {

    }
}
