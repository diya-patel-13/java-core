package collections;

import java.util.List;

class Vector
{
    public static void main(String[] args) {
        java.util.Vector<String> vec = new java.util.Vector<>();
        vec.add("Diya");
        vec.addAll(List.of("A","B","c"));
        System.out.println(vec.get(0));
        vec.removeElement("B");
        System.out.println(vec.indexOf("A"));
    }
}