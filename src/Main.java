import controller.EntryController;
import controller.ExitController;
import controller.InitializationController;
import domain.Vehicle;
import repository.*;
import service.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        FloorsRepository floorsRepository=new FloorsRepository();
        SlotRepository slotRepository=new SlotRepository();
        InitializationRepository initializationRepository =new InitializationRepository(floorsRepository,slotRepository);
        InitializationService initializationService =new InitializationService(initializationRepository);

        TicketRepository ticketRepository=new TicketRepository();
        TicketService ticketService=new TicketService(ticketRepository);
        SlotsService slotsService=new SlotsService(ticketService,slotRepository);

        PaymentService paymentService=new PaymentService();
        PricingRuleRepository pricingRuleRepository=new PricingRuleRepository();
        PricingRuleService pricingRuleService=new PricingRuleService(pricingRuleRepository);
        ReceiptService receiptService=new ReceiptService();


        //initialize the parking lot
        InitializationController parkingLotController=new InitializationController(initializationService);
        parkingLotController.initializeParkingLot();
        //enter vehicle assign ticket and slot if slot is empty
        Vehicle v1=new Vehicle("UP 78 ES 7672", Vehicle.VehicleType.BIKE);
        EntryController entryController =new EntryController(slotsService);
        entryController.enterVehicle(v1);
        //calculate total fee
        //pay fee
        ExitController exitController=new ExitController(paymentService,ticketService,pricingRuleService,slotsService,receiptService);
        exitController.exitVehicle();
        //mark ticket as not active
        //free the slot
        //generate receipt
        //flow is completed
    }
}