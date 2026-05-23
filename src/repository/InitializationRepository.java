package repository;

import domain.ParkingSlot;
import domain.Vehicle;

import java.util.ArrayList;
import java.util.List;

public class InitializationRepository {
    //for creating parking lot first i need to get floors
    //to get floors i need slots in that floors
    //so i need a floorsRepository
    FloorsRepository floorsRepository=new FloorsRepository();
    SlotRepository slotRepository=new SlotRepository();

    public InitializationRepository(FloorsRepository floorsRepository, SlotRepository slotRepository) {
        this.floorsRepository=floorsRepository;
        this.slotRepository=slotRepository;
    }

    public void addFloors(int levels){
        floorsRepository.addFloors(levels);
    }

    public void addSlotToFloor(int floorNum, Vehicle.VehicleType slotType, int count) {
        if(!floorsRepository.isFloorExist(floorNum)){
            System.out.println("Ravi");
            return;
        }
        List<ParkingSlot> parkingSlotList=new ArrayList<>();
        for(int i=0;i<count;i++){
            ParkingSlot parkingSlot=new ParkingSlot(floorNum,slotType,false);
            parkingSlotList.add(parkingSlot);
            slotRepository.addSlots(parkingSlot);
        }
        floorsRepository.addSlotsToFloor(floorNum,parkingSlotList);
    }

    public void logSlotsInEachFloors(int levels) {
        floorsRepository.logSlotsInEachFloors(levels);
    }
}
