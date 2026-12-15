package oop.polymorphism.RuntimePolymorphism;

class CreditCardPayment extends Payment {
    @Override
    void process() { System.out.println("Processing credit card payment"); }
}