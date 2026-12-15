package oop.object_clone.shallowClone;

public class CloningExample {
    public static void main(String[] args) {
        Person p1 = new Person(1,"diya");
        Person p2 = null;
        try {
            p2 = (Person) p1.clone();
        }
        catch (CloneNotSupportedException e) {
            System.out.println(e);
        }

        System.out.println("Original: " + p1.name);
        System.out.println("cloned: " + p2.name);
    }
}