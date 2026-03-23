import java.time.LocalDateTime;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("-----BUILDING THE PARKING LOT-----");

        Gate gate1 = new Gate("G1");
        Gate gate2 = new Gate("G2");
        List<Gate> gates = Arrays.asList(gate1, gate2);

        Map<Gate, Double> distSlot1 = new HashMap<>();
        distSlot1.put(gate1, 10.0);
        distSlot1.put(gate2, 50.0);

        Map<Gate, Double> distSlot2 = new HashMap<>();
        distSlot2.put(gate1, 40.0);
        distSlot2.put(gate2, 15.0);
        
        Map<Gate, Double> distSlot3 = new HashMap<>();
        distSlot3.put(gate1, 25.0);
        distSlot3.put(gate2, 25.0);

        Slot s1 = new Slot("L1-S1", SlotType.SMALL, distSlot1);
        Slot s2 = new Slot("L1-M1", SlotType.MEDIUM, distSlot2);
        Slot s3 = new Slot("L2-L1", SlotType.LARGE, distSlot3);

        Map<SlotType, List<Slot>> level1Map = new HashMap<>();
        level1Map.put(SlotType.SMALL, Arrays.asList(s1));
        level1Map.put(SlotType.MEDIUM, Arrays.asList(s2));

        Map<SlotType, List<Slot>> level2Map = new HashMap<>();
        level2Map.put(SlotType.LARGE, Arrays.asList(s3));

        Level level1 = new Level("Level-1", level1Map);
        Level level2 = new Level("Level-2", level2Map);
        List<Level> levels = Arrays.asList(level1, level2);

        Map<SlotType, Double> hourlyRates = new HashMap<>();
        hourlyRates.put(SlotType.SMALL, 10.0);
        hourlyRates.put(SlotType.MEDIUM, 20.0);
        hourlyRates.put(SlotType.LARGE, 50.0);
        
        RateCalculator calculator = new RateCalculator(hourlyRates);

        ParkingLot.create(levels, gates, calculator);
        ParkingLot parkingLot = ParkingLot.getInstance();

        System.out.println();
        System.out.println("-----Vehicle Is Coming-----");

        Vehicle bike = new TwoWheeler("KA_51_JK_6157");
        Vehicle myCar = new Car("KA_51_JL_1234");
        Vehicle bus = new Bus("KA_01_AB_1234");

        LocalDateTime twoHourAgo = LocalDateTime.now().minusHours(2);
        LocalDateTime oneHourAgo = LocalDateTime.now().minusHours(1);

       System.out.println("Bike arriving at Gate 1...");
        Ticket ticket1 = parkingLot.park(bike, gate1, oneHourAgo);
        if (ticket1 != null) {
            System.out.println("Ticket Generated -> Vehicle: " + ticket1.getVehicle().getVehicleNumber() + " [" + ticket1.getVehicle().getVehicleType() + "] | Slot: " + ticket1.getAssignedSlot().getSlotId());
        }

        System.out.println("Car arriving at Gate 2...");
        Ticket ticket2 = parkingLot.park(myCar, gate2, twoHourAgo);
        if (ticket2 != null) {
            System.out.println("Ticket Generated -> Vehicle: " + ticket2.getVehicle().getVehicleNumber() + " [" + ticket2.getVehicle().getVehicleType() + "] | Slot: " + ticket2.getAssignedSlot().getSlotId());
        }

        System.out.println("Bus arriving at Gate 1...");
        Ticket ticket3 = parkingLot.park(bus, gate1, oneHourAgo);
        if (ticket3 != null) {
            System.out.println("Ticket Generated -> Vehicle: " + ticket3.getVehicle().getVehicleNumber() + " [" + ticket3.getVehicle().getVehicleType() + "] | Slot: " + ticket3.getAssignedSlot().getSlotId());
        }

        System.out.println();
        System.out.println("PROCESSING EXITS");

        if (ticket1 != null) {
            System.out.println("-> Bike is leaving...");
            parkingLot.exit(ticket1, LocalDateTime.now());
        }

        if (ticket2 != null) {
            System.out.println("-> Car is leaving...");
            parkingLot.exit(ticket2, LocalDateTime.now());
        }

    }
}