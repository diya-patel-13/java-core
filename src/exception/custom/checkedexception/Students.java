package exception.custom.checkedexception;

public class Students{
    private String name;
    private int age;

    public Students(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void register() throws InvalidAgeException
    {
        if(age < 18)
        {
            throw new InvalidAgeException("Age must be more than 18");
        }

        System.out.println("Student registered successfully!");
        System.out.println("Student Name: " + name);
        System.out.println("Student Age: " + age);
    }
}