package java8.lambda;

import java.util.function.Predicate;

public class PredicateExample {
    public static void main(String[] args) {
        Predicate<Integer> checkEven = num -> num%2 == 0;

        System.out.println(checkEven.test(20));
        System.out.println(checkEven.test(13));

    }
}
