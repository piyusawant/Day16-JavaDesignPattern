package StrategyPattern;

interface PaymentStrategy
{
    void pay(double amount);
}

class CreditCardPayment implements PaymentStrategy
{
    private String cardNumber;
    public CreditCardPayment(String cardNumber)
    {
        this.cardNumber = cardNumber;
    }
    @Override
    public void pay(double amount)
    {
        System.out.println("Paid " + amount + "Using Credit Card." + cardNumber);
    }
}
class UpiPayment implements PaymentStrategy
{
    private String upiId;
    public UpiPayment(String upiId)
    {
        this.upiId = upiId;
    }
    @Override
    public void pay(double amount)
    {
        System.out.println("Paid " + amount + "Using UPI." + upiId);
    }
}

class CashPayment implements PaymentStrategy
{
    @Override
    public void pay(double amount)
    {
        System.out.println("Paid " + amount + "Using Cash");
    }
}
class PaymentContext
{
    private PaymentStrategy strategy;

    //alow changing strategy at runtime
    public void setPaymentStrategy(PaymentStrategy strategy)
    {
        this.strategy = strategy;
    }
    public void payAmount(double amount)
    {
        if(strategy == null)
        {
            throw new IllegalStateException("Payment Strategy not set");
        }
        strategy.pay(amount);
    }
}

public class StrategyExp
{
    public static void main(String[] args)
    {
        PaymentContext context = new PaymentContext();

        context.setPaymentStrategy(new CreditCardPayment("1234-1241"));
        context.payAmount(300);

        context.setPaymentStrategy(new UpiPayment("piyu@upi"));
        context.payAmount(1000);

        context.setPaymentStrategy(new CashPayment());
        context.payAmount(500);
    }
}
