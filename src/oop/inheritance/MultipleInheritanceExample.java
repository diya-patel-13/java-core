package oop.inheritance;

interface A {
    void display();
    void common();
}
interface B {
    void print();
    void common();
}
class C implements A, B {
    public void display() { System.out.println("Display method"); }
    public void print() { System.out.println("Print method"); }
    public void common(){ System.out.println("common method"); }
}
public class MultipleInheritanceExample {
    public static void main(String[] args) {
        C obj = new C();
        obj.display();
        obj.print();
        obj.common();
    }
}
