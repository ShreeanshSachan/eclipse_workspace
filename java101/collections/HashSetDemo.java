package collections;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetDemo {

    public static void main(String[] args) {

        HashSet<Integer> set = new HashSet<>();

        // add elements : O(1)
        set.add(10);
        set.add(20);
        set.add(30);
        set.add(20); // duplicate (ignored)

        // check existence : O(1)
        System.out.println("Contains 20? " + set.contains(20));

        // remove element : O(1)
        set.remove(10);

        // size
        System.out.println("Size: " + set.size());

        // iterate
        Iterator<Integer> it = set.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

        // empty check
        System.out.println("Is empty? " + set.isEmpty());

        // clear set
        set.clear();
    }
}

