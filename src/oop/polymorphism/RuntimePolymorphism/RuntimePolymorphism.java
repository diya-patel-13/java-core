package oop.polymorphism.RuntimePolymorphism;

public class RuntimePolymorphism{
    public static void main(String[] args) {
        Payment p = new CreditCardPayment();
        p.process();  // Runtime decides actual method

        p = new PayPalPayment();
        p.process();  // Different behavior, same reference
    }
}
