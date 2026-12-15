package collections;

import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

class Linklist
{
    public static void main(String[] args) {
        LinkedList<Integer> lst = new LinkedList<>();
        lst.addFirst(1);
        lst.offerFirst(2);
//        System.out.println(lst.get(1));
        lst.poll();
        List<Integer> arr = List.of(2,4,5);
        lst.addAll(arr);
        ListIterator it = lst.listIterator();
        while(it.hasNext())
        {
            System.out.println(it.next());
        }
    }
}