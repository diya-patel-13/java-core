package oop.object_clone.deepClone;

public class DeepCloneMain {
    public static void main(String[] args) throws CloneNotSupportedException {
        Country c1 = new Country("India");
        Address a1 = new Address("Delhi", c1);
        Employee e1 = new Employee(1,a1);

        Employee e2 = (Employee) e1.clone();

        e2.address.country.name = "USA";
        System.out.println(e1.address.country.name);
        System.out.println(e2.address.country.name); //deep clone so diff values
    }
}