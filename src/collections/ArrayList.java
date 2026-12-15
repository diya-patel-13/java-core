package collections;

import java.util.*;

class ArrayList {
    public static void main(String[] args) {
        List<String> l1 = new java.util.ArrayList<>();
        l1.add("diya");
        l1.add("meeet");
        l1.contains("diya");
        System.out.println(l1.get(0));
        l1.set(1,"meet");
        System.out.println(l1.get(1));
        System.out.println(l1.size());
        l1.add("diya");
        System.out.println(l1.indexOf("diya"));
        String[] arr = l1.toArray(new String[1]);
        System.out.println(arr[2]);

        Iterator<String> it = l1.iterator();
        while(it.hasNext())
        {
            System.out.println(it.next());
        }
        System.out.println("-------");
        ListIterator it1 = l1.listIterator();
        it1.next();
        while(it1.hasPrevious())
        {
            System.out.println(it1.previous());
        }
    }
}