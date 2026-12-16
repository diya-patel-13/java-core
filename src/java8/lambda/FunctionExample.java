package java8.lambda;

import java.util.function.Function;

public class FunctionExample {
    public static void main(String[] args) {
        Function<Integer,Integer> square = (num) -> num*num;

        System.out.println(square.apply(10));
    }
}
