package java8.optional;

import java.util.Optional;

class Student{
    private String name;

    Student(String name)
    {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
public class OptionalBasics {
    public static Optional<Student> findStudent(int id){
        if(id == 101)
        {
            return Optional.of(new Student("Diya"));
        }
        return Optional.empty();
    }

    public static void main(String[] args) {
        Optional<Student> student= findStudent(101);

        String name = student
                .map(Student::getName)
                .orElse("Not Found");

        System.out.println(name);
    }
}
