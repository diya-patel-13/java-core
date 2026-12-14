class CreditCardPayment implements Payment1 {
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using Credit Card");
    }
}