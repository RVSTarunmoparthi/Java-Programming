package collections;

import java.util.LinkedList;

public class LinkedListExample {
    public static void main(String[] args) {
        LinkedList<String> names = new LinkedList<>();
        names.add("John");
        names.addFirst("David");
        names.addLast("Tony");
        names.removeFirst();
        System.out.println(names); // [John, Tony]
    }
}
