package domain;

import java.time.LocalDateTime;
import java.util.UUID;

public class Ticket {
    private UUID ticketId;
    private UUID vehicleId;
    private UUID slotId;
    private LocalDateTime entryTime;
    private boolean isActive;

    public Ticket(UUID vehicleId,UUID slotId){
        UUID randomUUID=UUID.randomUUID();
        System.out.println("assigning vehicleId "+vehicleId+" to ticketId "+randomUUID);
        System.out.println("assigning slotId "+slotId+" to ticketId "+randomUUID);
        this.ticketId=randomUUID;
        this.vehicleId=vehicleId;
        this.slotId=slotId;
        this.entryTime=LocalDateTime.now();
        this.isActive=true;
    }


    public UUID getTicketId() {
        return ticketId;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public UUID getSlotId() {
        return slotId;
    }

    public void markTicketAsInactive() {
        isActive=false;
    }

    public UUID getvehicleId() {
        return vehicleId;
    }
}
