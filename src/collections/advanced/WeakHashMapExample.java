package collections.advanced;

import oop.shallow_deep_copy.Emp;

import java.util.WeakHashMap;

class Employee
{
    String name;

    Employee(String name)
    {
        this.name = name;
    }

    public String toString() {
        return name;
    }
}


public class WeakHashMapExample {
    public static void main(String[] args) {
        WeakHashMap<Employee,String> mp = new WeakHashMap<>();

        Employee emp1 = new Employee("Diya");
        Employee emp2 = new Employee("Meet");

        mp.put(emp1,"Developer");
        mp.put(emp2,"Tester");

        System.out.println("Before GC:");
        System.out.println(mp);

        emp1 = null;
        emp2 = null;

        System.gc();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("After GC:");
        System.out.println(mp);
    }
}
