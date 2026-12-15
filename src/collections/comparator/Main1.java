package collections.comparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main1 {

    public static void main(String[] args) {

        List<Student1> students = new ArrayList<>();

        students.add(new Student1(103, "Diya", 22));
        students.add(new Student1(101, "Rahul", 20));
        students.add(new Student1(102, "Aman", 21));

        Collections.sort(students, new AgeComparator());

        for (Student1 s : students) {
            System.out.println(s.name + " " + s.age);
        }
    }
}