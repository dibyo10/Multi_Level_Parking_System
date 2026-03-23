public class Bus extends Vehicle{

    public Bus(String vehicleNumber) {
        super(vehicleNumber);
    }

    @Override
    public VehicleType getVehicleType() {
        return VehicleType.BUS;
    }

    @Override
    public SlotType getSlotType() {
        return SlotType.LARGE;
    }
    
}
