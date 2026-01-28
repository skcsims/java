package demo;

import java.util.ArrayList;

public class ListIterator {

    public static void main(String[] args) {

        ArrayList<String> arr = new ArrayList<String>();
        arr.add("hello");
        arr.add("dear");
        arr.add("root");

        System.out.println(arr);

        // Printing elements in reverse order
        for (int i = arr.size() - 1; i >= 0; i--) {
            System.out.println(arr.get(i));
        }
    }
}
