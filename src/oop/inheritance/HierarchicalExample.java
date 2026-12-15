package oop.inheritance;

class Animal1{
    void eat() { System.out.println("Animals eat food"); }
}
class Dog1 extends Animal1 {
    void bark() { System.out.println("Dog barks"); }
    @Override
    public void eat()
    {
        System.out.println("Dog eat food");
    }
}
class Cat1 extends Animal1 {
    void meow() { System.out.println("Cat meows"); }
}
public class HierarchicalExample {
    public static void main(String[] args) {
        Animal1 a1 = new Animal1();
        a1.eat();

        //runtime polymorphism
        Animal1 a = new Dog1();
        a.eat();

        Dog1 d = new Dog1();
        d.eat();
        d.bark();

        Cat1 c = new Cat1();
        c.eat();
        c.meow();
    }
}
