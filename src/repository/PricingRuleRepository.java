package repository;

import domain.Vehicle;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class PricingRuleRepository {
    private double carParkingSlotHourlyPrice=100;
    private double carParkingSlotFlatPrice=500;
    private double bikeParkingSlotHourlyPrice=50;
    private double bikeParkingSlotFlatPrice=250;
    private double evParkingSlotHourlyPrice=150;
    private double evParkingSlotFlatPrice=750;
    private double truckParkingSlotHourlyPrice=200;
    private double truckParkingSlotFlatPrice=1000;

    private double getFlatPrice(Vehicle.VehicleType vehicleType){
        if(vehicleType== Vehicle.VehicleType.BIKE){
            return bikeParkingSlotFlatPrice;
        }else if(vehicleType== Vehicle.VehicleType.CAR){
            return carParkingSlotFlatPrice;
        }else if(vehicleType== Vehicle.VehicleType.EV){
            return evParkingSlotFlatPrice;
        }else if(vehicleType== Vehicle.VehicleType.TRUCK){
            return truckParkingSlotFlatPrice;
        }
        return 0;
    }

    private double getHourlyPrice(Vehicle.VehicleType vehicleType){
        if(vehicleType== Vehicle.VehicleType.BIKE){
            return bikeParkingSlotHourlyPrice;
        }else if(vehicleType== Vehicle.VehicleType.CAR){
            return carParkingSlotHourlyPrice;
        }else if(vehicleType== Vehicle.VehicleType.EV){
            return evParkingSlotHourlyPrice;
        }else if(vehicleType== Vehicle.VehicleType.TRUCK){
            return truckParkingSlotHourlyPrice;
        }
        return 0;
    }

    public double getTotalPrice(LocalDateTime entryTime,LocalDateTime exitTime){
        long minutes = ChronoUnit.MINUTES.between(entryTime, exitTime);
        long hours=minutes/60;
        long remainingMinutes=minutes%60;

        if(remainingMinutes>30){
            hours++;
        }
        //even if user parks for 5 minutes he/she has to pay for 1 hour that is minimum
       return Math.max(1,hours);
    }

}
