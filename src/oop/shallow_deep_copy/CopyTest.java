package oop.shallow_deep_copy;

public class CopyTest {
    public static void main(String[] args) throws CloneNotSupportedException {
        Emp e1 = new Emp("Ravi", new Addresss("Delhi"));
        Emp e2 = (Emp) e1.ShallowCopy();
        Emp e3 = (Emp) e1.DeepCopy();

        e2.addresss.city = "Mumbai";
//      e3.addresss.city = "Chennai";

        System.out.println("Original: " + e1.addresss.city);
        System.out.println("Shallow Copy: " + e2.addresss.city);
        System.out.println("Deep Copy: " + e3.addresss.city);
    }
}