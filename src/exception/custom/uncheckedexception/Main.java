package exception.custom.uncheckedexception;

public class Main {

    public static void main(String[] args) {

        Product product = new Product("Laptop", 10);

        try {
            product.purchase(5);
            product.purchase(8);

        }
        catch (InsufficientStockException e) {
            System.out.println(e.getMessage());
        }
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        finally {
            System.out.println("Shopping session completed.");
        }

    }
}
