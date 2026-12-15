package exception.custom.checkedexception;

public class StudentMain {
    public static void main(String[] args) {
        Students s1 = new Students("diya",20);
        Students s2 = new Students("Meet", 16);

        try{
            s1.register();
            s2.register();
//            s1.register();
        }
        catch (InvalidAgeException e)
        {
            System.out.println(e.getMessage());
        }
        finally {
            System.out.println("Registration process completed.");
        }
    }
}