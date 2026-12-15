package oop.encapsulation;

public class GetterSetterExample {
    public static void main(String[] args) {
        Stud s = new Stud();

        s.setName("Aman");
        s.setAge(22);

        System.out.println("Name: " + s.getName());
        System.out.println("Age: " + s.getAge());
        System.out.println("Role: " + s.getRole());
    }
}
