package oop.abstraction;

class CreditCardPayment1 implements Payment1 {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using Credit Card");
    }
}