package oop.aggregation;

public class AggregationExample {
    public static void main(String[] args) {
        Department dept = new Department("Computer Science");
        Teacher t1 = new Teacher("Neha", dept);
        Teacher t2 = new Teacher("Ravi", dept);

        t1.showInfo();
        t2.showInfo();
    }
}