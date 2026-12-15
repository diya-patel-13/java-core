package collections;

import java.util.HashSet;
import java.util.List;

class hashet{
    public static void main(String[] args) {
        HashSet<String> hst = new HashSet<>();
        hst.add("html");
        hst.add("one");
        hst.clear();
        System.out.println(hst);
        List<Integer> lst = List.of(1,2,4);
//        System.out.println(lst);
        HashSet<Integer> st = new HashSet<>(lst);
        System.out.println(st);
    }
}
