package oop.abstraction;

class PayPalPayment1 implements Payment1 {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using PayPal");
    }
}