package collections.comparable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Student implements Comparable<Student>
{
    int id;
    String name;
    int age;

    Student(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    @Override
    public int compareTo(Student obj)
    {
        return this.id-obj.id;
    }

}

public class Main {

    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();

        students.add(new Student(103, "Diya", 22));
        students.add(new Student(101, "Rahul", 20));
        students.add(new Student(102, "Aman", 21));

        Collections.sort(students);

        for (Student s : students) {
            System.out.println(s.id + " " + s.name);
        }
    }
}