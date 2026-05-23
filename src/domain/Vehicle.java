package domain;

import java.util.UUID;

public class Vehicle {
  private UUID vehicleId;
  private String licencePlate;
  private VehicleType vehicleType;

    public UUID getVehicleId() {
        return this.vehicleId;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public String getLicencePlate() {
        return licencePlate;
    }

    public enum VehicleType {
      BIKE,CAR,TRUCK,EV
  }

  public Vehicle(String licencePlate, VehicleType vehicleType){
      this.vehicleId=UUID.randomUUID();
      this.licencePlate=licencePlate;
      this.vehicleType=vehicleType;
  }
}
