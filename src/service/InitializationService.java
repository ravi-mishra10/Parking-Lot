package service;

import domain.ParkingSlot;
import domain.Vehicle;
import repository.InitializationRepository;

public class InitializationService {
    InitializationRepository initializationRepository;

    public InitializationService(InitializationRepository initializationRepository){
        this.initializationRepository=initializationRepository;
    }

    public void initializeParkingLot(){

        initializationRepository.addFloors(3);
        //now i need to add slots in floors
        initializationRepository.addSlotToFloor(0, Vehicle.VehicleType.BIKE ,35);
        initializationRepository.addSlotToFloor(0, Vehicle.VehicleType.EV,10);
        initializationRepository.addSlotToFloor(0, Vehicle.VehicleType.TRUCK,5);
        initializationRepository.addSlotToFloor(1, Vehicle.VehicleType.CAR,30);
        initializationRepository.addSlotToFloor(1, Vehicle.VehicleType.EV,15);
        initializationRepository.addSlotToFloor(2, Vehicle.VehicleType.CAR,25);
        initializationRepository.addSlotToFloor(2, Vehicle.VehicleType.BIKE,15);

        initializationRepository.logSlotsInEachFloors(3);

    }
}
