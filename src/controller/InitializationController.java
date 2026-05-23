package controller;

import service.InitializationService;

public class InitializationController {
    InitializationService initializationService;

    public InitializationController(InitializationService initializationService){
        this.initializationService=initializationService;
    }



    public void initializeParkingLot() {
        initializationService.initializeParkingLot();
    }
}
