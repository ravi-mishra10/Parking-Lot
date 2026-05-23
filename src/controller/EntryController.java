package controller;

import domain.Vehicle;
import service.SlotsService;

public class EntryController {

    SlotsService slotsService;

    public EntryController(SlotsService slotsService) {
        this.slotsService=slotsService;
    }

    public void enterVehicle(Vehicle vehicle) {
        slotsService.assignSlotToVehicle(vehicle);
    }
}

