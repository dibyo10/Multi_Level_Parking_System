public abstract  class Vehicle {
    private final String vehicleNumber;
    public Vehicle(String vehicleNumber){
        this.vehicleNumber = vehicleNumber;
    }
    public String getVehicleNumber(){
        return this.vehicleNumber;
    }

    public abstract VehicleType getVehicleType();
    public abstract SlotType getSlotType();
}
