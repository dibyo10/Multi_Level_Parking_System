
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

public class ParkingLot {

    private static ParkingLot instance = null;

    private final List<Level> levels;
    private final List<Gate> gates;
    private final RateCalculator rateCalculator;
    private final SlotStrategy slotStrategy;

    private ParkingLot(List<Level> levels, List<Gate> gates, RateCalculator rateCalculator, SlotStrategy slotStrategy) {
        this.levels = levels;
        this.gates = gates;
        this.rateCalculator = rateCalculator;
        this.slotStrategy = slotStrategy;
    }

    public List<Level> getLevels() {
        return levels;
    }

    public List<Gate> getGates() {
        return gates;
    }

    public RateCalculator getRateCalculator() {
        return rateCalculator;
    }

    public SlotStrategy getSlotStrategy() {
        return slotStrategy;
    }

    public static void create(List<Level> levels, List<Gate> gates, RateCalculator rateCalculator) {
        if (instance == null) {
            synchronized (ParkingLot.class) {
                if (instance == null) {
                    SlotStrategy strategy = new NearestSlot(levels);
                    instance = new ParkingLot(levels, gates, rateCalculator, strategy);
                    System.out.println("Parking Lot Created Successfully.");
                } else {
                    System.out.println("Parking Lot already exists!!");
                }
            }
        } else {
            System.out.println("Parking Lot already exists!!");
        }
    }

    public static ParkingLot getInstance() {
        if (instance == null) {
            throw new IllegalStateException("Call create() method to get instance");
        }
        return instance;
    }

    public Ticket park(Vehicle vehicle, Gate gate, LocalDateTime entryTime) {
        SlotType requiredType = vehicle.getSlotType();

        Slot slot = slotStrategy.findSlot(gate, requiredType);

        if (slot == null) {
            System.out.println("No Slot available for " + vehicle.getVehicleType());
            return null;
        }

        slot.parkVehicle();
        Ticket ticket = new Ticket(vehicle, slot, entryTime, gate);
        System.out.println(vehicle.getVehicleType() + " parked at " + slot.getSlotId());
        return ticket;
    }

    public Double exit(Ticket ticket, LocalDateTime exitTime) {
        Slot slot = ticket.getAssignedSlot();
        slot.removeVehicle();

        long hours = Duration.between(ticket.getEntryTime(), exitTime).toHours();
        double amount = rateCalculator.calculateRate(slot.getSlotType(), hours);

        System.out.println("Slot " + slot.getSlotId() + " is free now. Amount: " + amount);
        return amount;
    }

}
