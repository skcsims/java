package demo;

import java.util.*;

public class SetIteration {
    public static void main(String[] args) {
        Set<String> items = new LinkedHashSet<>();
        items.add("Apple");
        items.add("Banana");
        items.add("Mango");
        items.add("Orange");
        items.add("Grapes");

        System.out.println("Items using Iterator:");
        Iterator<String> itr = items.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        List<String> list = new ArrayList<>(items);

        System.out.println("\nItems in Reverse Order:");
        java.util.ListIterator<String> listItr =
                list.listIterator(list.size());

        while (listItr.hasPrevious()) {
            System.out.println(listItr.previous());
        }
    }
}
