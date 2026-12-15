package exception.custom.uncheckedexception;

public class Product {

    private String productName;
    private int availableStock;

    public Product(String productName, int availableStock) {
        this.productName = productName;
        this.availableStock = availableStock;
    }

    public void purchase(int quantity) {

        if (quantity <= 0) {
            throw new IllegalArgumentException("Purchase quantity must be greater than zero");
        }

        if (quantity > availableStock) {

            throw new InsufficientStockException("Insufficient stock! Available stock: " + availableStock);
        }

        availableStock = availableStock - quantity;

        System.out.println("Purchase successful!");
        System.out.println("Product: " + productName);
        System.out.println("Purchased quantity: " + quantity);
        System.out.println("Remaining stock: " + availableStock);
    }
}