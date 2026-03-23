
import java.util.Map;

public class Slot {

    private final String slotId;
    private final SlotType slotType;
    private boolean isAvailable;
    private final Map<Gate, Double> distanceToGates;

    public Slot(String slotID, SlotType slotType, Map<Gate, Double> distanceToGates) {
        this.slotId = slotID;
        this.slotType = slotType;
        this.isAvailable = true;
        this.distanceToGates = distanceToGates;
    }

    public String getSlotId() {
        return this.slotId;
    }

    public SlotType getSlotType() {
        return this.slotType;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public double getDistanceToGate(Gate gate) {
        return distanceToGates.getOrDefault(gate, Double.MAX_VALUE);
    }

    public void parkVehicle() {
        this.isAvailable = false;
    }

    public void removeVehicle() {
        this.isAvailable = true;
    }
}
