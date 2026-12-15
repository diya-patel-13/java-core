package oop.polymorphism.RuntimePolymorphism;

class PayPalPayment extends Payment {
    @Override
    void process() { System.out.println("Processing PayPal payment"); }
}