package service;

import java.util.UUID;

public class ReceiptService {


    public void generateReceipt(UUID ticketId, double totalAmount) {
        System.out.println("Vehicle with ticketId "+ticketId+" is exiting and the total amount "+totalAmount+" is paid. Please to do business with you");
    }
}
