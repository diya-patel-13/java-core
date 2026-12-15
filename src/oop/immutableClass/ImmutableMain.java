package oop.immutableClass;

class Address1{
    String city;

    public Address1(String city){
        this.city = city;
    }
}

final class Employee1
{
    private final int id;
    private final Address1 address1;

    public Employee1(int id,Address1 address1)
    {
        this.id = id;
        // Defensive copy

        //if normally assign that this object refernces to object passed in parameter and when that change
        //this object address also get changed
        this.address1 = new Address1(address1.city);
    }

    public int getId() {
        return id;
    }

    public Address1 getAddress() {

        // Return a copy, not the original object
        // so no modification happend through Address object reference
        return new Address1(address1.city);
    }
}

public class ImmutableMain {
    public static void main(String[] args) {

        Address1 a = new Address1("Delhi");

        Employee1 e1 = new Employee1(1, a);

        // Modify original Address
        a.city = "Mumbai";

        System.out.println(e1.getAddress().city); //no update

        // Modify the Address returned by getter
        Address1 temp = e1.getAddress();
        temp.city = "Pune";

        System.out.println(e1.getAddress().city); // no update
    }
}