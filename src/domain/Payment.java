package domain;

import java.util.UUID;

public class Payment {
    private UUID paymentId;
    private UUID receiptId;
    private Double totalFee;
    private PaymentGateway paymentGateway;
    private PaymentStatus paymentStatus;

    public enum PaymentStatus{
        PENDING, SUCCESSFUL, FAILED
    }

    public enum PaymentGateway  {
        RAZORPAY,PAYTM,STRIPE
    }
}
