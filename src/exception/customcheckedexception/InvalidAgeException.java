package exception.customcheckedexception;

public class InvalidAgeException extends Exception{
    public InvalidAgeException(String message)
    {
        super(message);
    }
}