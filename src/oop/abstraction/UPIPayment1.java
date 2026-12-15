package oop.abstraction;

class UPIPayment1 implements Payment1 {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using UPI");
    }
}