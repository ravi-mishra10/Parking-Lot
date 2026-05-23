package adapter;

public class RazorPayAdapter implements PaymentAdapter{
    @Override
    public boolean pay(double amount) {
        return true;
    }
}
