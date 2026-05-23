package adapter;

public class StripeAdapter implements PaymentAdapter{
    @Override
    public boolean pay(double amount) {
        return true;
    }
}
