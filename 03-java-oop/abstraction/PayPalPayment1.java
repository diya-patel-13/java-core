class PayPalPayment1 implements Payment1 {
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using PayPal");
    }
}