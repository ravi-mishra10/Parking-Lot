package repository;

import domain.Ticket;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class TicketRepository {
    Map<UUID, Ticket> assignedTickets=new ConcurrentHashMap<>();
    public void getTicket(UUID parkingSlotId, UUID vehicleId) {
        System.out.println("The slot which is assigning to ticket is "+parkingSlotId);
        Ticket ticket=new Ticket(vehicleId,parkingSlotId);
        System.out.println("The slot which is assigned is "+ticket.getSlotId());
        assignedTickets.put(ticket.getTicketId(),ticket);
    }

    public Ticket getExitingVehicle() {
        System.out.println("assigned ticket size"+assignedTickets.size());
        if(assignedTickets.isEmpty()){
            return null;
        }

        for(Ticket ticket:assignedTickets.values()){
            return ticket;
        }
        return null;
    }

    public void markTicketAsInactive(UUID ticketId) {
        Ticket ticket=assignedTickets.get(ticketId);
        ticket.markTicketAsInactive();
        assignedTickets.remove(ticketId);
        System.out.println("Ticket is inactive for ticketId "+ticketId);
    }
}
