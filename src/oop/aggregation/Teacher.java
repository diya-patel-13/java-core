package oop.aggregation;

class Teacher {
    String name;
    Department department; // Aggregation

    Teacher(String name, Department department) {
        this.name = name;
        this.department = department;
    }

    void showInfo() {
        System.out.println(name + " belongs to " + department.name + " department.");
    }
}