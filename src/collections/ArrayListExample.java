package collections;

import java.util.ArrayList;
import java.util.List;

public class ArrayListExample {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("David");
        names.add("John");
        names.add("Tony");
        names.remove(1);
        names.set(1, "Alex");
        System.out.println(names); // [David, Alex]
    }
}
