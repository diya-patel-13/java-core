package oop.object_clone.deepClone;

public class Employee implements Cloneable{
    int id;
    Address address;

    Employee(int id, Address address)
    {
        this.id = id;
        this.address = address;
    }

    public Object clone() throws CloneNotSupportedException{
        Employee e = (Employee) super.clone();
        e.address = (Address) address.clone();
        return e;
    }
}