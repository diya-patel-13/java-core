package oop.abstraction;

public class PaymentDemo {
    public static void main(String[] args) {
        Payment1 payment;

        // User chooses Credit Card
        payment = new CreditCardPayment1();
        payment.pay(1000);

        // User switches to PayPal
        payment = new PayPalPayment1();
        payment.pay(500);
    }
}