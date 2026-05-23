package domain;

import java.time.LocalDateTime;
import java.util.UUID;

public class Receipt {
    private UUID receiptId;
    private UUID ticketId;
    private LocalDateTime exitTime;
    private Double totalFee;
    private PaymentStatus paymentStatus;

    public enum PaymentStatus{
        PENDING, SUCCESSFUL, FAILED
    }

}
