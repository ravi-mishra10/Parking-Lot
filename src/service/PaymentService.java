package service;

import adapter.PaymentAdapter;
import adapter.RazorPayAdapter;
import adapter.StripeAdapter;

public class PaymentService {


    public boolean payTotalAmount(double totalAmount){
        PaymentAdapter razorPayPaymentGateway=new RazorPayAdapter();
        boolean isPaymentSuccessfull=razorPayPaymentGateway.pay(totalAmount);
        if(isPaymentSuccessfull){
            return true;
        }
        PaymentAdapter stripePaymentGateway=new StripeAdapter();
        isPaymentSuccessfull=stripePaymentGateway.pay(totalAmount);
        //[EDGE CASE] will have to handle case where the payment is failed
        return isPaymentSuccessfull;
    }
}
