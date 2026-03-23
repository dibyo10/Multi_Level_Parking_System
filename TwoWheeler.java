public class TwoWheeler extends Vehicle{

    public TwoWheeler(String vehicleNumber) {
        super(vehicleNumber);
    }

    @Override
    public VehicleType getVehicleType() {
        return VehicleType.TWO_WHEELER;
    }

    @Override
    public SlotType getSlotType() {
        return SlotType.SMALL;
    }
    
}
