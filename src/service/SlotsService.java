package service;

import domain.ParkingSlot;
import domain.Ticket;
import domain.Vehicle;
import repository.SlotRepository;

import java.util.UUID;

public class SlotsService {
    SlotRepository slotRepository;
    TicketService ticketService;

    public SlotsService(TicketService ticketService, SlotRepository slotRepository) {
        this.slotRepository=slotRepository;
        this.ticketService=ticketService;
    }

    public void assignSlotToVehicle(Vehicle vehicle) {
        ParkingSlot emptySlot=slotRepository.isSlotAvailable(vehicle.getVehicleType());
        System.out.println("The empty slot is "+emptySlot.getParkingSlotId());
        if(emptySlot==null) {
            System.out.println("Slot for vehicle with licence plate "+vehicle.getLicencePlate()+" is not assigned as no slots are empty");
            return;
        }
        //assign ticker to vehicle
        ticketService.assignTicket(emptySlot.getParkingSlotId(),vehicle.getVehicleId());
        //assign slot to vehicle
        slotRepository.assignSlotToVehicle(vehicle,emptySlot);
    }

    public void releaseSlot(UUID slotId) {
        slotRepository.releaseSlot(slotId);
    }
}
