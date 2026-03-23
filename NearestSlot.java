
import java.util.List;

public class NearestSlot implements SlotStrategy{

    private final List<Level> levels;

    public NearestSlot(List<Level> levels){
        this.levels = levels;
    }

    @Override
    public Slot findSlot(Gate gate , SlotType slotType){
        Slot nearestSlot = null;
        double minDistance = Double.MAX_VALUE;

        for(Level level: levels){
            List<Slot> slots = level.getSlotByType(slotType);
            for(Slot slot : slots){
                if(slot.isAvailable()){
                    double distance = slot.getDistanceToGate(gate);
                    if(distance < minDistance){
                        minDistance = distance;
                        nearestSlot = slot;
                    }
                }
            }

        }
        return nearestSlot;
    }
    
}
