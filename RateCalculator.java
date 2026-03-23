import java.util.Map;

public class RateCalculator {

    private final Map<SlotType, Double> rateMap;

    public RateCalculator(Map<SlotType, Double> rateMap) {
        this.rateMap = rateMap;
    }

    public double calculateRate(SlotType type, long durationHours) {
        if (durationHours == 0) {
            durationHours = 1;
        }
        return rateMap.getOrDefault(type, 0.0) * durationHours;
    }
}