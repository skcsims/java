package demo;

import java.util.*;
public class SetOperations {
    public static void main(String[] args) {
        Set<String> hset = new HashSet<String>();
        hset.add("Apple");
        hset.add("Mango");
        hset.add("Banana");
        hset.add("Papaya");
        hset.add("Grapes");

        System.out.println("After Using Add Function: " + hset);

        hset.remove("Mango");
        System.out.println("After Using Remove Function: " + hset);

        String check = "Papaya";

        System.out.println(hset);
        System.out.println("Contain " + check + " is " + hset.contains(check) + ".");

        Set<String> hset1 = new HashSet<String>();
        hset1.addAll(Arrays.asList(new String[] { "ABC", "XYZ", "MNO", "EFG" }));

        Set<String> hset2 = new HashSet<String>();
        hset2.addAll(Arrays.asList(new String[] { "KLM", "HIJ", "PQR", "STY" }));

        Set<String> union = new HashSet<String>(hset1);
        union.addAll(hset2);

        System.out.println("Union of the hset1 and hset2 Set: ");
        System.out.println(union);
    }
}
