package collections;

import java.util.LinkedHashSet;

public class LinkedHashSetDemo {

    public static void main(String[] args) {

        LinkedHashSet<String> set = new LinkedHashSet<>();

        // add elements
        set.add("Apple");
        set.add("Banana");
        set.add("Orange");
        set.add("Apple"); // duplicate ignored

        // check existence
        System.out.println("Contains Banana? " + set.contains("Banana"));

        // remove element
        set.remove("Orange");

        // iteration (in insertion order)
        for (String s : set) {
            System.out.println(s);
        }

        // size
        System.out.println("Size: " + set.size());

        // clear
        set.clear();
    }
}

