package service;

import domain.Ticket;
import repository.TicketRepository;

import java.util.UUID;

public class TicketService {
    TicketRepository ticketRepository;

    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository=ticketRepository;
    }

    public void assignTicket(UUID parkingSlotId, UUID vehicleId) {
        ticketRepository.getTicket(parkingSlotId,vehicleId);
    }

    public Ticket getExitingVehicle() {
        return ticketRepository.getExitingVehicle();
    }

    public void markTicketAsInactive(UUID ticketId) {
        ticketRepository.markTicketAsInactive(ticketId);
    }
}
