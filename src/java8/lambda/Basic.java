package java8.lambda;

import java.util.Arrays;
import java.util.List;

public class Basic {
    public static void main(String[] args) {
        MyInterface obj = () ->{
            System.out.println("hello from lambda expression");
        };

        obj.display();
    }
}

