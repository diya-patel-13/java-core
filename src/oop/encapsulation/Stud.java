package oop.encapsulation;

class Stud {
    //data hiding
    private String name;
    private int age;
    private final String role = "student";

    //to access private data
    public String getName() {
        return name;
    }

    //to modify private data
    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public String getRole()
    {
        return role;
    }

    public void setAge(int age) {
        if (age > 0) { // basic validation
            this.age = age;
        } else {
            System.out.println("Invalid age!");
        }
    }
}

