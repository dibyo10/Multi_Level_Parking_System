
import java.time.LocalDateTime;
import java.util.UUID;

public class Ticket {

    private final String ticketId;
    private final Vehicle vehicle;
    private final Slot assignedSlot;
    private final LocalDateTime entryTime;
    private final Gate entryGate;

    public Ticket(Vehicle vehicle, Slot assignedSlot, LocalDateTime entryTime, Gate entryGate) {
        this.ticketId = UUID.randomUUID().toString();
        this.vehicle = vehicle;
        this.assignedSlot = assignedSlot;
        this.entryTime = entryTime;
        this.entryGate = entryGate;
    }

    public String getTicketId() {
        return ticketId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public Gate getEntryGate() {
        return entryGate;
    }

    public Slot getAssignedSlot() {
        return this.assignedSlot;
    }

    public LocalDateTime getEntryTime() {
        return this.entryTime;
    }

}
