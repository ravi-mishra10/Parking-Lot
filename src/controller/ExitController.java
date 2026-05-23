package controller;

import domain.Ticket;
import service.*;

import java.time.LocalDateTime;

public class ExitController {
    PaymentService paymentService;
    TicketService ticketService;
    PricingRuleService pricingRuleService;
    SlotsService slotsService;
    ReceiptService receiptService;

    public ExitController(PaymentService paymentService, TicketService ticketService, PricingRuleService pricingRuleService, SlotsService slotsService, ReceiptService receiptService) {
        this.paymentService=paymentService;
        this.ticketService=ticketService;
        this.pricingRuleService=pricingRuleService;
        this.slotsService=slotsService;
        this.receiptService=receiptService;
    }

    public void exitVehicle() {
        //simulating exitting scenario
        Ticket exittingVehicleTicket=ticketService.getExitingVehicle();
        System.out.println("exittingVehicleTicket slotId is "+exittingVehicleTicket.getSlotId()+" with ticketId "+exittingVehicleTicket.getTicketId()+" with vehicleId is "+exittingVehicleTicket.getvehicleId());
        if(exittingVehicleTicket==null){
            System.out.println("exiting vehicle ticket is null");
            return;
        }
        System.out.println("Vehicle exiting with ticket Id "+exittingVehicleTicket.getTicketId());
        //calculating total amount
        double totalAmount=calculateTotalAmount(exittingVehicleTicket);
        System.out.println("Total amount is "+totalAmount);
        //paying the amount
        boolean isSuccessfull=paymentService.payTotalAmount(totalAmount);
        if(!isSuccessfull){
            //[EDGE CASE] if payment failed then what we have to do
            System.out.println("Payment failed");
            return;
        }
        System.out.println("Payment succeeded for ticket id "+exittingVehicleTicket.getTicketId());
        //releasing the slot
        slotsService.releaseSlot(exittingVehicleTicket.getSlotId());
        //Mark ticket as not active
        ticketService.markTicketAsInactive(exittingVehicleTicket.getTicketId());
        //generate receipt
        receiptService.generateReceipt(exittingVehicleTicket.getvehicleId(),totalAmount);

    }

    public double calculateTotalAmount(Ticket exittingVehicleTicket){
        return pricingRuleService.getPrice(exittingVehicleTicket.getEntryTime(), LocalDateTime.now().plusHours(2));
    }


}
