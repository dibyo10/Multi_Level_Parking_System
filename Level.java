
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Level {

    private final String levelId;
    private final Map<SlotType, List<Slot>> slotMapping;

    public String getLevelId() {
        return levelId;
    }

    public Level(String levelID, Map<SlotType, List<Slot>> slotMapping) {
        this.levelId = levelID;
        this.slotMapping = slotMapping;
    }

    public List<Slot> getSlotByType(SlotType slotType){
        return slotMapping.getOrDefault(slotType , new ArrayList<>());
    }

}
