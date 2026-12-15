package exception.builtin;

public class basic {
    public static void main(String[] args) {
        int a = 10;
        int b = 0;

        try{
            int ans = a/b;
            System.out.println(ans);
        }
        catch(ArithmeticException e)
        {
            System.out.println("Cannot divide by zero");
        }

        System.out.println("Program completed");
    }
}