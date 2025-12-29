package FactoryPattern;
import java.util.Scanner;

 interface Payment
{
    void pay(double amount);
}
class CreaditcardPayment implements Payment
{
    @Override
    public void pay(double amount)
    {
        System.out.println("Payment in Ruppes: " + amount + " done using Credit Card");
    }
}
class UpiPayment implements Payment
{
    @Override
    public void pay(double amount)
    {
        System.out.println("Payment in Ruppes: " + amount + " done using UPI ");
    }
}
class CashPayment implements Payment
{
    @Override
    public void pay(double amount)
    {
        System.out.println("Payment in Ruppes: " + amount + " done using Cash ");
    }
}

class PaymentFactory
{
      public static Payment getPayment(String paymentType)
      {
          if(paymentType == null)
          {
              return null;
          }
          switch (paymentType.toUpperCase())
          {
              case "CREDIT":
                  return new CreaditcardPayment();

              case "UPI":
                  return new UpiPayment();

              case "CASH":
                  return new CashPayment();

              default :
                  throw new IllegalArgumentException("Invalid Payment Type:" + paymentType);
          }
      }
}

public class PaymentApp
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Payment Type (CREDIT / UPI / CASH): ");
        String type = sc.nextLine();

        System.out.println("Enter the Amount: ");
        double amount = sc.nextDouble();

        Payment payment = PaymentFactory.getPayment(type);
        payment.pay(amount);

        sc.close();
    }
}