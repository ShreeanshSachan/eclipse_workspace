package collections;

import java.util.TreeSet;

public class TreeSetDemo {

    public static void main(String[] args) {

        TreeSet<Integer> set = new TreeSet<>();

        // add elements
        set.add(40);
        set.add(10);
        set.add(30);
        set.add(20);

        // duplicate ignored
        set.add(20);

        // sorted output
        System.out.println("TreeSet: " + set);

        // navigation methods
        System.out.println("First: " + set.first());
        System.out.println("Last: " + set.last());
        System.out.println("Higher than 20: " + set.higher(20));
        System.out.println("Lower than 30: " + set.lower(30));

        // remove element
        set.remove(10);

        // iterate
        for (Integer i : set) {
            System.out.println(i);
        }
    }
}

