package java8.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamExample {
    public static void main(String[] args) {
        List<Integer> number = Arrays.asList(10,15,20,25,30);

        List<Integer> evenNumber =
                number.stream()
                        .filter(num -> num%2 == 0)
                        .map(num -> num*2)
                        .sorted()
                        .collect(Collectors.toList());

        System.out.println(number);
        System.out.println(evenNumber);
    }
}
