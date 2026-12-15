package exception.builtin;

import java.util.Scanner;

public class BankingMain {
    static int balance = 10000;

    static void checkBalance()
    {
        System.out.println("Current Balance: " + balance);
    }

    static void depositeMoney(int amount)
    {
        if(amount <= 0)
        {
            throw new IllegalArgumentException("Deposit amount must be greater than zero");
        }
        balance += amount;
        System.out.println("Amount deposited successfully!");
        System.out.println("Updated Balance: " + balance);
    }

    static void withdrawMoney(int amount) throws ArithmeticException
    {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }

        if(amount > balance)
        {
            throw new ArithmeticException("Insufficiend balance in your account");
        }

        balance -= amount;
        System.out.println("Withdrawal successful!");
        System.out.println("Remaining Balance: " + balance);
    }

    static void transferMoney(int amount) throws Exception
    {
        if (amount <= 0) {
            throw new IllegalArgumentException("Transfer amount must be positive");
        }

        if (amount > balance) {
            throw new Exception("Insufficient balance for transfer");
        }

        balance = balance - amount;

        System.out.println("Transfer successful!");
        System.out.println("Remaining Balance: " + balance);
    }


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.println("===== BANKING SYSTEM =====");

            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Transfer Money");

            System.out.print("Enter your choice: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    checkBalance();
                    break;

                case 2:

                    System.out.print("Enter deposit amount: ");

                    int depositAmount =
                            Integer.parseInt(sc.nextLine());

                    depositeMoney(depositAmount);
                    break;

                case 3:

                    System.out.print("Enter withdrawal amount: ");

                    int withdrawAmount =
                            Integer.parseInt(sc.nextLine());

                    withdrawMoney(withdrawAmount);
                    break;

                case 4:

                    System.out.print("Enter transfer amount: ");

                    int transferAmount =
                            Integer.parseInt(sc.nextLine());

                    transferMoney(transferAmount);
                    break;

                default:

                    throw new IllegalArgumentException(
                            "Invalid menu choice"
                    );
            }

        }
        catch (NumberFormatException e) {

            System.out.println(
                    "Please enter a valid numeric value"
            );

        }
        catch (IllegalArgumentException e) {

            System.out.println(
                    "Invalid input: " + e.getMessage()
            );

        }
        catch (ArithmeticException e) {

            System.out.println(
                    "Transaction failed: " + e.getMessage()
            );

        }
        catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );

        }
        finally {

            System.out.println(
                    "Thank you!!"
            );

            sc.close();

            System.out.println("Resources closed.");
        }

    }
}