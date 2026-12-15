package exception;

class AccountFetchException extends Exception {
    public AccountFetchException(String message, Throwable cause) {
        super(message, cause);
    }
}

public class Chaining {

    static void fetchAccount() throws AccountFetchException {

        try {
            throw new RuntimeException("Database connection failed");
        }
        catch (RuntimeException e) {
            throw new AccountFetchException("Unable to fetch account details", e);
        }
    }

    public static void main(String[] args) {
        try {
            fetchAccount();
        }
        catch (AccountFetchException e) {
            System.out.println("Main Exception: " + e.getMessage());
            System.out.println("Original Cause: " + e.getCause());
        }
    }
}